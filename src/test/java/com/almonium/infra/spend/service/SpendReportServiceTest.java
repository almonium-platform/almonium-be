package com.almonium.infra.spend.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.almonium.analyzer.analyzer.repository.PassageTranslationRepository;
import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.config.properties.OpenAiProperties;
import com.almonium.infra.spend.client.OpenAiCostsClient;
import com.almonium.infra.spend.dto.SpendReport;
import com.almonium.learning.almo.dto.AlmoSpendLine;
import com.almonium.learning.almo.repository.AlmoTurnRepository;
import com.almonium.learning.book.dto.response.BooksSpendLine;
import com.almonium.learning.book.service.StudioClient;
import com.almonium.learning.daily.repository.DailyReadStore;
import com.almonium.learning.lexicon.dto.SenseComparisonSpendLine;
import com.almonium.learning.lexicon.repository.SenseComparisonStore;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SpendReportServiceTest {
    @Mock
    private AlmoTurnRepository turnRepository;

    @Mock
    private SenseComparisonStore comparisonStore;

    @Mock
    private DailyReadStore dailyReads;

    @Mock
    private PassageTranslationRepository translations;

    @Mock
    private StudioClient bookProcessor;

    @Mock
    private OpenAiCostsClient costsClient;

    private OpenAiProperties properties;
    private SpendReportService service;

    @BeforeEach
    void setUp() {
        properties = new OpenAiProperties();
        OpenAiProperties.ModelPrice mini = new OpenAiProperties.ModelPrice();
        mini.setInput(new BigDecimal("0.40"));
        mini.setCachedInput(new BigDecimal("0.10"));
        mini.setOutput(new BigDecimal("1.60"));
        properties.getPricing().put("gpt-4.1-mini", mini);
        service = new SpendReportService(
                turnRepository, comparisonStore, dailyReads, translations, bookProcessor, costsClient, properties);
    }

    @Test
    void includesDailyReads() {
        when(dailyReads.spendBetween(any(), any()))
                .thenReturn(List.of(new com.almonium.learning.daily.dto.DailyRead.Usage("gpt-4.1-mini", 1, 1000, 500)));
        var report = service.report(7);
        assertThat(report.estimatedUsd()).isEqualByComparingTo("0.0012");
        assertThat(report.estimated().getFirst().feature()).isEqualTo("daily-read");
    }

    @Test
    void googleIsPricedByProductAndModelSeparatelyFromOpenAi() {
        when(translations.googleUsageBetween(any(), any()))
                .thenReturn(List.of(
                        new PassageTranslationRepository.GoogleUsage("reader", "translation-llm", 3, 1000, 1200),
                        new PassageTranslationRepository.GoogleUsage("extension", "nmt", 1, 200, 90)));
        var report = service.report(7);
        assertThat(report.estimatedUsd()).isZero();
        var meter = report.googleTranslations();
        assertThat(meter.requests()).isEqualTo(4);
        assertThat(meter.inputCharacters()).isEqualTo(1200);
        assertThat(meter.outputCharacters()).isEqualTo(1290);
        assertThat(meter.listUsd()).isEqualByComparingTo("0.026");
        assertThat(meter.lines())
                .extracting(SpendReport.TranslationLine::product)
                .containsExactly("reader", "extension");
    }

    @Test
    void includesDiscoverTranslations() {
        when(translations.spendBetween(any(), any()))
                .thenReturn(List.of(new PassageTranslationRepository.Spend("gpt-4.1-mini", 2, 1000, 500)));
        var report = service.report(7);
        assertThat(report.estimated()).singleElement().satisfies(line -> {
            assertThat(line.feature()).isEqualTo("translation");
            assertThat(line.estimatedUsd()).isEqualByComparingTo("0.0012");
        });
    }

    @Test
    void pricesAlmoFromTheTableAndTakesBookDollarsAsGiven() {
        when(turnRepository.spendBetween(any(), any()))
                .thenReturn(List.of(new AlmoSpendLine("gpt-4.1-mini", 3, 1_000_000, 250_000)));
        when(comparisonStore.spendBetween(any(), any()))
                .thenReturn(List.of(new SenseComparisonSpendLine("gpt-4.1-mini", 4, 2_000, 500)));
        when(bookProcessor.aiSpend(any(), any()))
                .thenReturn(List.of(new BooksSpendLine(
                        "translation", "gpt-5.6-terra", 2, 500, 100, 200, 0, new BigDecimal("0.550000"))));
        when(costsClient.dailyCosts(any(), anyInt()))
                .thenReturn(List.of(
                        new OpenAiCostsClient.DailyCost(
                                LocalDate.of(2026, 9, 5), "proj_a", "gpt-4.1-mini, input", new BigDecimal("0.4")),
                        new OpenAiCostsClient.DailyCost(
                                LocalDate.of(2026, 9, 6), "proj_a", "gpt-4.1-mini, output", new BigDecimal("0.5"))));

        SpendReport report = service.report(7);

        assertThat(report.estimated())
                .containsExactly(
                        new SpendReport.EstimatedLine(
                                "almo", "chat", "gpt-4.1-mini", 3, 1_000_000, 0, 250_000, new BigDecimal("0.800000")),
                        new SpendReport.EstimatedLine(
                                "discover", "comparison", "gpt-4.1-mini", 4, 2_000, 0, 500, new BigDecimal("0.001600")),
                        new SpendReport.EstimatedLine(
                                "books", "translation", "gpt-5.6-terra", 2, 500, 100, 200, new BigDecimal("0.550000")));
        assertThat(report.estimatedUsd()).isEqualByComparingTo("1.3516");
        assertThat(report.actual()).hasSize(2);
        assertThat(report.actualUsd()).isEqualByComparingTo("0.9");
        assertThat(report.actualFetchedAt()).isNotNull();
        assertThat(report.warnings()).isEmpty();
        assertThat(Duration.between(report.since(), report.until())).isGreaterThan(Duration.ofDays(6));
    }

    @Test
    void aDatedSnapshotIsPricedAsTheAliasItResolvedFrom() {
        OpenAiProperties.ModelPrice base = new OpenAiProperties.ModelPrice();
        base.setInput(new BigDecimal("2.00"));
        base.setCachedInput(new BigDecimal("0.50"));
        base.setOutput(new BigDecimal("8.00"));
        properties.getPricing().put("gpt-4.1", base);
        when(turnRepository.spendBetween(any(), any()))
                .thenReturn(List.of(new AlmoSpendLine("gpt-4.1-mini-2025-04-14", 1, 1_000_000, 0)));
        when(bookProcessor.aiSpend(any(), any())).thenReturn(List.of());
        when(costsClient.dailyCosts(any(), anyInt())).thenReturn(List.of());

        SpendReport report = service.report(1);

        assertThat(report.estimated()).singleElement().satisfies(line -> {
            assertThat(line.model()).isEqualTo("gpt-4.1-mini-2025-04-14");
            assertThat(line.estimatedUsd()).isEqualByComparingTo("0.40");
        });
        assertThat(report.warnings()).isEmpty();
    }

    @Test
    void anUnpricedModelKeepsItsTokensAndSaysSo() {
        when(turnRepository.spendBetween(any(), any())).thenReturn(List.of(new AlmoSpendLine("gpt-6", 4, 10, 5)));
        when(bookProcessor.aiSpend(any(), any())).thenReturn(List.of());
        when(costsClient.dailyCosts(any(), anyInt())).thenReturn(List.of());

        SpendReport report = service.report(1);

        assertThat(report.estimated()).singleElement().satisfies(line -> {
            assertThat(line.estimatedUsd()).isNull();
            assertThat(line.inputTokens()).isEqualTo(10);
        });
        assertThat(report.estimatedUsd()).isEqualByComparingTo("0");
        assertThat(report.warnings())
                .singleElement()
                .asString()
                .contains("gpt-6")
                .contains("4 Almo turns");
    }

    @Test
    void meteredButUnchargedLineItemsAreCalledADiscount() {
        when(turnRepository.spendBetween(any(), any()))
                .thenReturn(List.of(new AlmoSpendLine("gpt-4.1-mini", 1, 1_000_000, 0)));
        when(bookProcessor.aiSpend(any(), any())).thenReturn(List.of());
        when(costsClient.dailyCosts(any(), anyInt()))
                .thenReturn(List.of(
                        new OpenAiCostsClient.DailyCost(
                                LocalDate.of(2026, 9, 5), "proj_a", "gpt-4.1-mini, input", BigDecimal.ZERO),
                        new OpenAiCostsClient.DailyCost(
                                LocalDate.of(2026, 9, 5), "proj_a", "gpt-4.1-mini, output", new BigDecimal("0.01"))));

        SpendReport report = service.report(7);

        assertThat(report.actualUsd()).isEqualByComparingTo("0.01");
        assertThat(report.warnings())
                .singleElement()
                .asString()
                .contains("1 line items")
                .contains("discount");
    }

    @Test
    void unreachableUpstreamsLeaveTheirSideEmptyWithAWarning() {
        when(turnRepository.spendBetween(any(), any())).thenReturn(List.of());
        when(bookProcessor.aiSpend(any(), any())).thenThrow(new ApiIntegrationException("down"));
        when(costsClient.dailyCosts(any(), anyInt())).thenThrow(new ApiIntegrationException("down"));

        SpendReport report = service.report(30);

        assertThat(report.estimated()).isEmpty();
        assertThat(report.actual()).isEmpty();
        assertThat(report.actualFetchedAt()).isNull();
        assertThat(report.warnings()).hasSize(2);
    }

    @Test
    void theBillIsFetchedOncePerWindowWhileTheCacheHolds() {
        when(turnRepository.spendBetween(any(), any())).thenReturn(List.of());
        when(bookProcessor.aiSpend(any(), any())).thenReturn(List.of());
        when(costsClient.dailyCosts(any(), anyInt())).thenReturn(List.of());

        Instant firstFetch = service.report(30).actualFetchedAt();
        service.report(30);
        service.report(7);

        verify(costsClient, times(2)).dailyCosts(any(), anyInt());
        assertThat(firstFetch).isNotNull();
    }
}

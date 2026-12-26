package com.almonium.user.core.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.almonium.subscription.dto.response.PlanDto;
import com.almonium.subscription.mapper.PlanSubscriptionMapper;
import com.almonium.subscription.model.entity.Plan;
import com.almonium.subscription.model.entity.enums.Entitlement;
import com.almonium.subscription.repository.PlanLimitRepository;
import com.almonium.subscription.repository.PlanRepository;
import com.almonium.subscription.service.CountryPrices;
import com.almonium.subscription.service.PaddlePriceCatalog;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class PlanServiceTest {
    private static final Optional<String> UKRAINE = Optional.of("UA");

    @Mock
    PlanRepository planRepository;

    @Mock
    PlanLimitRepository planLimitRepository;

    @Mock
    PlanSubscriptionMapper planSubscriptionMapper;

    @Mock
    CountryPrices countryPrices;

    @Mock
    PaddlePriceCatalog priceCatalog;

    @InjectMocks
    PlanService planService;

    @BeforeEach
    void setUp() {
        Plan monthly = plan(2L, Plan.Type.MONTHLY);
        Plan yearly = plan(3L, Plan.Type.YEARLY);
        when(planRepository.findAllByTypeInAndActiveTrue(any())).thenReturn(List.of(monthly, yearly));
        when(planRepository.findFirstByEntitlementOrderById(Entitlement.PREMIUM))
                .thenReturn(Optional.of(monthly));
        when(planLimitRepository.findByPlanId(2L)).thenReturn(List.of());
        when(planSubscriptionMapper.toDto(monthly))
                .thenReturn(new PlanDto(2L, "PREMIUM", Plan.Type.MONTHLY, null, 12.0, null, Map.of()));
        when(planSubscriptionMapper.toDto(yearly))
                .thenReturn(new PlanDto(3L, "PREMIUM", Plan.Type.YEARLY, null, 120.0, 80.0, Map.of()));
        when(priceCatalog.priceIdFor(Plan.Type.MONTHLY, false)).thenReturn("pri_monthly");
        when(priceCatalog.priceIdFor(Plan.Type.YEARLY, false)).thenReturn("pri_annual");
        when(priceCatalog.priceIdFor(Plan.Type.MONTHLY, true)).thenReturn("pri_founder_monthly");
        when(priceCatalog.priceIdFor(Plan.Type.YEARLY, true)).thenReturn("pri_founder_annual");
        when(countryPrices.priceIn(any(), any())).thenReturn(Optional.empty());
    }

    @Test
    void aVisitorIsShownWhatTheirCountryIsCharged() {
        when(countryPrices.priceIn("pri_monthly", UKRAINE)).thenReturn(Optional.of(7.0));
        when(countryPrices.priceIn("pri_annual", UKRAINE)).thenReturn(Optional.of(70.0));
        when(countryPrices.priceIn("pri_founder_annual", UKRAINE)).thenReturn(Optional.of(50.0));

        List<PlanDto> plans = planService.plansPricedFor(UKRAINE);

        assertThat(plans).extracting(PlanDto::price).containsExactly(7.0, 70.0);
        assertThat(plans).extracting(PlanDto::founderPrice).containsExactly(null, 50.0);
    }

    @Test
    void thePlansOwnAmountsAreStatedWhilePaddleHasNotAnswered() {
        List<PlanDto> plans = planService.plansPricedFor(UKRAINE);

        assertThat(plans).extracting(PlanDto::price).containsExactly(12.0, 120.0);
        assertThat(plans).extracting(PlanDto::founderPrice).containsExactly(null, 80.0);
    }

    @Test
    void aPlanWithNoFounderAmountIsNotGivenOne() {
        when(countryPrices.priceIn("pri_founder_monthly", UKRAINE)).thenReturn(Optional.of(5.0));

        assertThat(planService.plansPricedFor(UKRAINE).getFirst().founderPrice())
                .isNull();
    }

    private static Plan plan(long id, Plan.Type type) {
        return Plan.builder()
                .id(id)
                .name("PREMIUM")
                .type(type)
                .entitlement(Entitlement.PREMIUM)
                .active(true)
                .build();
    }
}

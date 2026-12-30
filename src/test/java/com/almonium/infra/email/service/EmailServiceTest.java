package com.almonium.infra.email.service;

import static lombok.AccessLevel.PRIVATE;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import com.almonium.config.properties.AppProperties;
import com.almonium.infra.email.dto.EmailDto;
import com.almonium.util.HtmlFileWriter;
import java.io.IOException;
import java.util.Base64;
import lombok.experimental.FieldDefaults;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.io.ClassPathResource;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

@ExtendWith(MockitoExtension.class)
@FieldDefaults(level = PRIVATE)
public class EmailServiceTest {
    EmailService emailService;

    @Mock
    HtmlFileWriter htmlFileWriter;

    final AppProperties appProperties = new AppProperties();
    final RestTemplate restTemplate = new RestTemplate();
    final MockRestServiceServer server =
            MockRestServiceServer.bindTo(restTemplate).build();

    @BeforeEach
    void setUp() {
        var email = appProperties.getEmail();
        email.setApiUrl("https://mail.example/send");
        email.setFromName("Almonium");
        email.setFromAddress("sender@example.com");
        emailService = new EmailService(restTemplate, htmlFileWriter, appProperties);
    }

    @DisplayName("Should save email to file when email sending is disabled")
    @Test
    void givenEmailSendingDisabled_whenSendEmail_thenSaveToFile() {
        // Arrange
        EmailDto emailDto = new EmailDto("test@example.com", "Test Subject", "Test Body");
        appProperties.getEmail().setDryRun(true);

        // Act
        emailService.sendEmail(emailDto);

        // Assert
        verify(htmlFileWriter).saveEmailToFile(emailDto);
    }

    @Test
    void sendsTheMatchingInlinePngWithTheHtml() throws IOException {
        String html = "<img src=\"cid:almonium-wordmark\">";
        var png = new ClassPathResource("email-templates/_fragments/wordmark-white.png");
        server.expect(requestTo("https://mail.example/send"))
                .andExpect(jsonPath("$.htmlbody").value(html))
                .andExpect(jsonPath("$.inline_images.length()").value(1))
                .andExpect(jsonPath("$.inline_images[0].cid").value("almonium-wordmark"))
                .andExpect(jsonPath("$.inline_images[0].mime_type").value("image/png"))
                .andExpect(jsonPath("$.inline_images[0].content")
                        .value(Base64.getEncoder().encodeToString(png.getContentAsByteArray())))
                .andRespond(withSuccess());

        emailService.sendEmail(new EmailDto("test@example.com", "Subject", html));
        server.verify();
    }

    @Test
    void omitsInlineImagesForUnbrandedMail() {
        server.expect(requestTo("https://mail.example/send"))
                .andExpect(jsonPath("$.inline_images").doesNotExist())
                .andRespond(withSuccess());

        emailService.sendEmail(new EmailDto("test@example.com", "Subject", "<pre>Rights report</pre>"));
        server.verify();
    }
}

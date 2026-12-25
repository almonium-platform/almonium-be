package com.almonium;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.config.GoogleCloudTestConfig;
import com.almonium.config.PostgresContainer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Import;
import org.springframework.security.core.userdetails.UserDetailsService;

@SpringBootTest
@Import(GoogleCloudTestConfig.class)
@ImportTestcontainers(PostgresContainer.class)
public class ApplicationContextLoadTest {
    @Autowired
    ApplicationContext context;

    @Test
    void contextLoads() {}

    // Spring Boot's default user, "user" with a random password written to the log, is switched off in
    // AlmoniumApp: nothing here signs in with a name and a password.
    @Test
    void makesNoUserToSignInWithAPassword() {
        assertThat(context.getBeanNamesForType(UserDetailsService.class)).isEmpty();
    }
}

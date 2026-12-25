package com.almonium;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;

// Nobody signs in here with a name and a password: every request is authenticated by the Firebase
// session filter, and form login and HTTP Basic are off (WebSecurityConfig). Left in, Spring Boot's
// default still made a user called "user" that nothing accepted, and wrote a new random password
// for it to the log at every start.
@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class AlmoniumApp {
    public static void main(String[] args) {
        SpringApplication.run(AlmoniumApp.class, args);
    }
}

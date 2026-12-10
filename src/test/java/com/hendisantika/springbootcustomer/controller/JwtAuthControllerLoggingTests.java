package com.hendisantika.springbootcustomer.controller;

import com.hendisantika.springbootcustomer.dto.JwtRequest;
import com.hendisantika.springbootcustomer.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Created by IntelliJ IDEA.
 * Project : springboot-customer
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Link : s.id/hendisantika
 * Date: 11/12/26
 * Time: 06.02
 */
@SpringBootTest
@ExtendWith(OutputCaptureExtension.class)
class JwtAuthControllerLoggingTests {

    private static final String SECRET = "super-secret-password-123";

    @Autowired
    private JwtAuthController jwtAuthController;

    @Test
    void toStringDoesNotExposePassword() {
        assertThat(new JwtRequest("hendisantika", SECRET).toString())
                .contains("hendisantika").doesNotContain(SECRET);
        assertThat(new User(1L, "Hendi", "Santika", "hendisantika", SECRET, "Admin").toString())
                .contains("hendisantika").doesNotContain(SECRET);
    }

    @Test
    void authenticationLogsUsernameButNotPassword(CapturedOutput output) {
        // wrong password: request is logged before authentication fails
        try {
            jwtAuthController.createAuthenticationToken(new JwtRequest("hendisantika", SECRET));
        } catch (Exception expected) {
            // INVALID_CREDENTIALS
        }

        assertThat(output.getOut()).contains("Authentication request for user 'hendisantika'");
        assertThat(output.getAll()).doesNotContain(SECRET);
    }
}

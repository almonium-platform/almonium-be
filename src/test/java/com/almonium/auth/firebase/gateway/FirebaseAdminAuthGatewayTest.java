package com.almonium.auth.firebase.gateway;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import org.junit.jupiter.api.Test;

class FirebaseAdminAuthGatewayTest {
    @Test
    void missingResetLinkIsAnEmptyResult() throws FirebaseAuthException {
        FirebaseAuth auth = mock(FirebaseAuth.class);
        when(auth.generatePasswordResetLink(eq("missing@example.com"), any(ActionCodeSettings.class)))
                .thenReturn(null);
        FirebaseAdminAuthGateway gateway = new FirebaseAdminAuthGateway(auth, mock(FirebaseApp.class));

        assertThat(gateway.generatePasswordResetLink("missing@example.com", "https://almonium.com/reset-password"))
                .isEmpty();
    }
}

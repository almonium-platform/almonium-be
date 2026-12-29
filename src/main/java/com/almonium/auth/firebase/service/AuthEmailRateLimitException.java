package com.almonium.auth.firebase.service;

public class AuthEmailRateLimitException extends RuntimeException {
    public AuthEmailRateLimitException() {
        super("Please wait a minute before requesting another email.");
    }
}

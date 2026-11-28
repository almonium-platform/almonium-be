package com.almonium.learning.wanted.service;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * "Read the original" refused before any wait (W23). The sentence is for the reader and may change; the code is for
 * the client, which decides what sits under the sentence and must never read the wording to do it.
 */
@Getter
public class LiveBookRefusal extends RuntimeException {
    public enum Code {
        NOT_IN_COUNTRY(HttpStatus.CONFLICT),
        UNDER_COPYRIGHT(HttpStatus.CONFLICT),
        NO_FREE_TEXT(HttpStatus.CONFLICT),
        YEAR_UNKNOWN(HttpStatus.CONFLICT),
        ONE_AT_A_TIME(HttpStatus.TOO_MANY_REQUESTS),
        BUSY(HttpStatus.TOO_MANY_REQUESTS),
        DAILY_LIMIT(HttpStatus.TOO_MANY_REQUESTS);

        private final HttpStatus status;

        Code(HttpStatus status) {
            this.status = status;
        }

        public HttpStatus status() {
            return status;
        }
    }

    private final Code code;

    public LiveBookRefusal(Code code, String sentence) {
        super(sentence);
        this.code = code;
    }
}

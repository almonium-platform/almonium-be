package com.almonium.learning.book.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * A work's pitch as the Studio sends it once its claims were checked: {@code language} is the interface language it
 * is written in, {@code hook} the shelf's one line, {@code whyRead} the book page's paragraph.
 */
public record BookPitchRequest(
        @NotBlank @Size(max = 180) String workSlug,
        @NotBlank @Size(max = 12) String language,
        @NotBlank @Size(max = 160) String hook,
        @NotBlank @Size(max = 900) String whyRead) {}

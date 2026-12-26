package com.almonium.learning.book.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;

/**
 * What a work is about, as the Studio sends it: {@code scheme} names the list the codes come from and its version
 * ({@code thema-1.7}), {@code codes} are that list's own codes, the most telling first. A code is kept as written;
 * the backend does not know the list.
 */
public record BookSubjectsRequest(
        @NotBlank @Size(max = 180) String workSlug,
        @NotBlank @Size(max = 24) String scheme,
        @NotEmpty @Size(max = 32) List<@NotBlank @Pattern(regexp = "[A-Z0-9][A-Z0-9-]{0,15}") String> codes) {}

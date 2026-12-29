package com.almonium.learning.book.dto.response;

import java.time.Instant;

/** One first chapter readers want the rest of, as the Studio is told. */
public record RestRequestRow(String editionSlug, long readers, Instant firstAskedAt) {}

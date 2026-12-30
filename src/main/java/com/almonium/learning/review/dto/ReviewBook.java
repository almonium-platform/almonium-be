package com.almonium.learning.review.dto;

import java.util.UUID;

public record ReviewBook(
        UUID bookId, String title, String author, String workSlug, String editionSlug, long saved, long due) {}

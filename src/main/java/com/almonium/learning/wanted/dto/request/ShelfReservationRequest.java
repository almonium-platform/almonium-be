package com.almonium.learning.wanted.dto.request;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

/** A catalogue work the studio wants on the shelf as its original text alone: no levels, no translations. */
public record ShelfReservationRequest(@NotNull UUID catalogWorkId) {}

package com.almonium.learning.almo.dto;

import java.time.Instant;

/** Shared across languages. A null time means the learner can ask now. */
public record AlmoAllowanceDto(int dailyLimit, Instant nextReplyAt) {}

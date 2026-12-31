package com.almonium.learning.almo.dto;

import com.almonium.analyzer.translator.model.enums.Language;
import jakarta.validation.constraints.NotBlank;

/** The learner's message Almo is asked to answer. */
public record AlmoReplyRequest(@NotBlank String userMessageId, Language bridge) {}

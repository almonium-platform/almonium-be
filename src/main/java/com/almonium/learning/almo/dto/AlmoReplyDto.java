package com.almonium.learning.almo.dto;

/** The last allowed reply succeeds and carries the time the next slot opens. Only a refusal sets ceilingReached. */
public record AlmoReplyDto(
        String replyMessageId,
        boolean ceilingReached,
        AlmoAllowanceDto allowance,
        String memorySuggestion,
        String memoryScope) {
    public AlmoReplyDto(String replyMessageId, boolean ceilingReached, AlmoAllowanceDto allowance) {
        this(replyMessageId, ceilingReached, allowance, null, null);
    }
}

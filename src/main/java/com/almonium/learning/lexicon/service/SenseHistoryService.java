package com.almonium.learning.lexicon.service;

import com.almonium.card.core.repository.LearningItemRepository;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.dto.response.SenseHistoryResponse;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * One sense across the versions of its entry, as the dictionary tells it, with how many cards of this environment
 * were saved from the sense, so an editor sees who a change would reach.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SenseHistoryService {
    private final Dictionary dictionary;
    private final LearningItemRepository learningItemRepository;

    public SenseHistoryResponse history(UUID key) {
        return new SenseHistoryResponse(
                key, learningItemRepository.countBySenseKey(key), dictionary.senseVersions(key));
    }
}

package com.almonium.learning.almo.controller;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.annotation.Auth;
import com.almonium.config.aspect.SkipLogging;
import com.almonium.learning.almo.dto.AlmoAllowanceDto;
import com.almonium.learning.almo.dto.AlmoChatDto;
import com.almonium.learning.almo.dto.AlmoPreferencesDto;
import com.almonium.learning.almo.dto.AlmoReplyDto;
import com.almonium.learning.almo.dto.AlmoReplyRequest;
import com.almonium.learning.almo.service.AlmoAllowanceService;
import com.almonium.learning.almo.service.AlmoChatService;
import com.almonium.user.core.model.entity.User;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

/**
 * Chat with Almo. The messages themselves travel through Stream like any other chat's; this is only the part Stream
 * cannot do - the channels' existence, and the reply.
 */
@Tag(name = "Almo", description = "The conversation partner who speaks from the learner's deck")
@RestController
@RequestMapping("/almo/chats")
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class AlmoChatController {
    AlmoChatService almoChatService;
    AlmoAllowanceService allowances;
    ObjectMapper json;

    @GetMapping("/allowance")
    public AlmoAllowanceDto allowance(@Auth User user) {
        return allowances.current(user);
    }

    @GetMapping("/{language}/preferences")
    public AlmoPreferencesDto preferences(@Auth User user, @PathVariable Language language) {
        return almoChatService.preferences(user, language);
    }

    @PutMapping("/{language}/preferences")
    public AlmoPreferencesDto savePreferences(
            @Auth User user, @PathVariable Language language, @Valid @RequestBody AlmoPreferencesDto preferences) {
        return almoChatService.savePreferences(user, language, preferences);
    }

    /** One channel per active target language for any signed-in learner. Safe to call on every load. */
    @PostMapping
    public ResponseEntity<List<AlmoChatDto>> ensureChats(@Auth User user) {
        return ResponseEntity.ok(almoChatService.ensureChats(user));
    }

    /** Asks Almo to answer a message the learner just sent in that language's channel. */
    @SkipLogging
    @PostMapping("/{language}/replies")
    public ResponseEntity<AlmoReplyDto> reply(
            @PathVariable Language language, @Valid @RequestBody AlmoReplyRequest request, @Auth User user) {
        return ResponseEntity.ok(
                almoChatService.reply(user, language, request.userMessageId(), request.bridge(), null));
    }

    /** Only the requesting tab sees the preview. Stream owns the one durable chat message. */
    @SkipLogging
    @PostMapping(value = "/{language}/replies", params = "stream=true")
    public void replyStream(
            @PathVariable Language language,
            @Valid @RequestBody AlmoReplyRequest request,
            @Auth User user,
            HttpServletResponse response) {
        response.setHeader("Cache-Control", "no-store");
        response.setHeader("X-Accel-Buffering", "no");
        try {
            var result = almoChatService.reply(
                    user,
                    language,
                    request.userMessageId(),
                    request.bridge(),
                    text -> emit(response, Map.of("preview", text)));
            emit(response, result);
        } catch (RuntimeException failure) {
            if (!response.isCommitted()) throw failure;
            emit(response, Map.of("error", "unavailable"));
        }
    }

    private void emit(HttpServletResponse response, Object frame) {
        try {
            if (!response.isCommitted()) response.setContentType("application/x-ndjson;charset=UTF-8");
            var output = response.getOutputStream();
            output.write(json.writeValueAsBytes(frame));
            output.write('\n');
            output.flush();
        } catch (IOException disconnected) {
            // Closing the tab must not release the claim and repurchase a reply already in progress.
        }
    }
}

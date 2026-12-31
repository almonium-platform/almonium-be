package com.almonium.learning.fluency;

import com.almonium.analyzer.client.exception.ApiIntegrationException;
import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.annotation.Auth;
import com.almonium.config.aspect.SkipLogging;
import com.almonium.user.core.model.entity.User;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/fluency/{language}")
@RequiredArgsConstructor
@SkipLogging
public class FluencyController {
    private final FluencyService trainer;
    private final ObjectMapper json;

    @GetMapping("/reviews")
    public List<FluencyService.Review> reviews(
            @Auth User user, @PathVariable Language language, @RequestParam Language bridge) {
        return trainer.suggestions(user, language, bridge);
    }

    @DeleteMapping("/reviews/{id}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    public void forget(@Auth User user, @PathVariable Language language, @PathVariable UUID id) {
        trainer.forget(user, language, id);
    }

    @PostMapping("/prompts")
    public FluencyService.Prompts prompts(
            @Auth User user, @PathVariable Language language, @RequestParam Language bridge) {
        return trainer.prompts(user, language, bridge);
    }

    @PostMapping("/feedback")
    public FluencyService.Feedback feedback(
            @Auth User user, @PathVariable Language language, @Valid @RequestBody FluencyService.Attempt attempt) {
        return trainer.feedback(user, language, attempt);
    }

    @PostMapping("/feedback/stream")
    public void feedbackStream(
            @Auth User user,
            @PathVariable Language language,
            @Valid @RequestBody FluencyService.Attempt attempt,
            HttpServletResponse response) {
        response.setHeader("Cache-Control", "no-store");
        response.setHeader("X-Accel-Buffering", "no");
        try {
            var result = trainer.feedback(user, language, attempt, draft -> emit(response, "draft", draft));
            emit(response, "feedback", result);
        } catch (ApiIntegrationException failure) {
            if (!response.isCommitted()) throw failure;
            emit(response, "error", "unavailable");
        }
    }

    private void emit(HttpServletResponse response, String key, Object value) {
        try {
            if (!response.isCommitted()) response.setContentType("application/x-ndjson;charset=UTF-8");
            var output = response.getOutputStream();
            output.write(json.writeValueAsBytes(Map.of(key, value)));
            output.write('\n');
            output.flush();
        } catch (IOException disconnected) {
            throw new UncheckedIOException(disconnected);
        }
    }
}

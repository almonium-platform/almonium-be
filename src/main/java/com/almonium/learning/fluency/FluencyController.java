package com.almonium.learning.fluency;

import com.almonium.analyzer.translator.model.enums.Language;
import com.almonium.auth.common.annotation.Auth;
import com.almonium.config.aspect.SkipLogging;
import com.almonium.user.core.model.entity.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fluency/{language}")
@RequiredArgsConstructor
@SkipLogging
public class FluencyController {
    private final FluencyService trainer;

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
}

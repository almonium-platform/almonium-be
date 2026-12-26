package com.almonium.subscription.controller.open;

import static lombok.AccessLevel.PRIVATE;

import com.almonium.learning.rights.service.ReaderLocation;
import com.almonium.subscription.dto.response.PlanDto;
import com.almonium.user.core.service.PlanService;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "App Info")
@RestController
@RequestMapping("/public/plans")
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class PlanController {
    PlanService planService;
    ReaderLocation readerLocation;

    /** The amounts are the ones this visitor is charged: a plan costs less in some countries. */
    @GetMapping
    public ResponseEntity<List<PlanDto>> getPlans() {
        return ResponseEntity.ok(planService.plansPricedFor(readerLocation.detectedCountry()));
    }
}

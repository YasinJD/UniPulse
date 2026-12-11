package com.cortex.unipulse.appeal.controller;

import com.cortex.unipulse.appeal.dto.AppealDto;
import com.cortex.unipulse.appeal.dto.CreateAppealRequest;
import com.cortex.unipulse.appeal.dto.UpdateAppealRequest;
import com.cortex.unipulse.appeal.service.AppealService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/appeals")
@RequiredArgsConstructor
public class AppealController {

    private final AppealService appealService;

    @GetMapping
    public List<AppealDto> getAllAppeals() {
        return appealService.getAllAppeals();
    }

    @GetMapping("/{id}")
    public AppealDto getAppealById(@PathVariable UUID id) {
        return appealService.getAppealById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AppealDto createAppeal(
            @Valid @RequestBody CreateAppealRequest request
    ) {
        return appealService.createAppeal(request);
    }

    @PutMapping("/{id}")
    public AppealDto updateAppeal(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateAppealRequest request
    ) {
        return appealService.updateAppeal(id, request);
    }
}


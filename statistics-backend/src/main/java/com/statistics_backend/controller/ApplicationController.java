package com.statistics_backend.controller;

import com.statistics_backend.model.ApplicationPlayer;
import com.statistics_backend.service.application.ApplicationService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    @Autowired
    public ApplicationController(final ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping("/{applicationId}/players")
    public ResponseEntity<List<ApplicationPlayer>> getPlayersForTeam(@PathVariable String applicationId) {
        return ResponseEntity.ok(applicationService.getPlayersForTeam(applicationId));
    }
}

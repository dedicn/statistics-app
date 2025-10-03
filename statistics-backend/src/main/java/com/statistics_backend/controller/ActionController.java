package com.statistics_backend.controller;

import com.statistics_backend.dto.ActionDto;
import com.statistics_backend.dto.ActionRequest;
import com.statistics_backend.model.Action;
import com.statistics_backend.service.action.ActionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/actions")
public class ActionController {

    private final ActionService actionService;

    @Autowired
    public ActionController(final ActionService actionService) {
        this.actionService = actionService;
    }

    @PostMapping
    public ResponseEntity<ActionDto> save(@RequestBody ActionRequest request) {
        Action saved = actionService.save(Action.of(request));
        return ResponseEntity.ok(ActionDto.from(saved));
    }

    @DeleteMapping("/{actionId}")
    public ResponseEntity<Void> delete(@PathVariable String actionId) {
        actionService.delete(actionId);
        return ResponseEntity.ok().build();
    }
}

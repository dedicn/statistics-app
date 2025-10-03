package com.statistics_backend.controller;

import com.statistics_backend.dto.GameDto;
import com.statistics_backend.dto.GameRequest;
import com.statistics_backend.dto.GroupDto;
import com.statistics_backend.service.game.GameService;
import com.statistics_backend.service.group.GroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups")
public class GroupController {

    private final GroupService groupService;
    private final GameService gameService;

    @Autowired
    GroupController(final GroupService groupService, final GameService gameService) {
        this.groupService = groupService;
        this.gameService = gameService;
    }

    @GetMapping("/{groupId}")
    public ResponseEntity<GroupDto> get(@PathVariable final String groupId) {
        return ResponseEntity.ok(groupService.getById(groupId));
    }

    @GetMapping("/{groupId}/games")
    public ResponseEntity<List<GameDto>> getGamesForGroup(@PathVariable final String groupId) {
        return ResponseEntity.ok(gameService.getByGroupId(groupId));
    }

    @PutMapping("/{groupId}")
    public ResponseEntity<Void> update(@PathVariable final String groupId, @RequestBody final GroupDto groupDto) {
        groupService.update(groupId, groupDto);
        return ResponseEntity.ok().build();
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping()
    public ResponseEntity<List<GroupDto>> getGroupsByTournamentId(@RequestParam final String tournamentId) {
        return ResponseEntity.ok(groupService.getByTournamentId(tournamentId));
    }
}

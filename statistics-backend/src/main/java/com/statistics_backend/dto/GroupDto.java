package com.statistics_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.statistics_backend.model.Group;

import java.util.Comparator;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GroupDto {
    private String id;
    private String tournamentId;
    private String name;
    private List<GroupTeamDto> teams;

    public static GroupDto from(Group group) {
        return GroupDto.builder()
                .id(group.getId())
                .tournamentId(group.getTournamentId())
                .name(group.getName())
                .teams(group.getTeams() != null
                        ? group.getTeams().stream()
                        .map(GroupTeamDto::from)
                        .sorted(Comparator.comparingInt(GroupTeamDto::getPoints).reversed())
                        .toList()
                        : null)
                .build();
    }

    public Group toEntity() {
        Group entity = new Group();
        entity.setId(this.id);
        entity.setTournamentId(this.tournamentId);
        entity.setName(this.name);
        entity.setTeams(this.teams != null
                ? this.teams.stream()
                .map(GroupTeamDto::toEntity)
                .toList()
                : null);
        return entity;
    }
}

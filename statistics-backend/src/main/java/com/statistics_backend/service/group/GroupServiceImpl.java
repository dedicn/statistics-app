package com.statistics_backend.service.group;

import com.statistics_backend.dto.GroupTeamDto;
import com.statistics_backend.dto.GroupDto;
import com.statistics_backend.model.Game;
import com.statistics_backend.model.Group;
import com.statistics_backend.repository.GameRepository;
import com.statistics_backend.repository.GroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupServiceImpl implements GroupService {
    private final GroupRepository groupRepository;

    @Autowired
    public GroupServiceImpl(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    public GroupDto getById(String groupId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("There is no game with id: " + groupId));

        return GroupDto.from(group);
    }

    @Override
    public void update(String groupId, GroupDto groupDto) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found with id: " + groupId));

        group.setTournamentId(groupDto.getTournamentId());
        group.setName(groupDto.getName());
        group.setTeams(groupDto.getTeams() != null
                ? groupDto.getTeams().stream()
                .map(GroupTeamDto::toEntity)
                .toList()
                : null);

        groupRepository.save(group);
        System.out.println("Group successfully updated");
    }

    @Override
    public List<GroupDto> getByTournamentId(String tournamentId) {
        List<Group> groups = groupRepository.findByTournamentId(tournamentId);

        if (groups.isEmpty()) {
            throw new RuntimeException("Group not found with tournament id: " + tournamentId);
        }

        return groups.stream().map(GroupDto::from).toList();
    }

}

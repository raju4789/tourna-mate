package com.tournament.management.mappers;



import java.time.LocalDateTime;
import java.util.UUID;


import com.tournament.management.dto.AddMatchResultRequest;
import com.tournament.management.dto.PointsTableDTO;
import com.tournament.management.dto.TeamDTO;
import com.tournament.management.dto.TournamentDTO;
import com.tournament.management.entity.app.MatchResult;
import com.tournament.management.entity.app.PointsTable;
import com.tournament.management.entity.app.Team;
import com.tournament.management.entity.app.Tournament;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TournamentManagementMappers {

    private final ModelMapper modelMapper;

    public MatchResult mapMatchResultRequestDTOToMatchResult(AddMatchResultRequest addMatchResultRequest) {
        MatchResult matchResult = modelMapper.map(addMatchResultRequest, MatchResult.class);
        // ModelMapper's loose matching can wrongly map fields by type (e.g. tournamentId -> matchId).
        // The match id is DB-generated (IDENTITY); force it null so Hibernate treats this as a new entity.
        matchResult.setMatchId(null);
        // JPA Auditing will automatically set recordCreatedBy, recordCreatedDate
        // from @CreatedBy and @CreatedDate annotations in BaseEntity
        matchResult.setActive(true);
        return matchResult;
    }

    public PointsTableDTO mapPointsTableToPointsTableDTO(PointsTable pointsTable, String teamName) {
        PointsTableDTO pointsTableDTO = modelMapper.map(pointsTable, PointsTableDTO.class);
        pointsTableDTO.setTeamName(teamName);
        return pointsTableDTO;
    }

    public TournamentDTO mapTournamentToTournamentDTO(Tournament tournament) {
        return modelMapper.map(tournament, TournamentDTO.class);
    }

    public TeamDTO mapTeamToTeamDTO(Team team) {
        return modelMapper.map(team, TeamDTO.class);
    }

}

package com.tournament.management.service;

import com.tournament.management.dto.PointsTableByTournamentResponse;
import com.tournament.management.dto.PointsTableDTO;
import com.tournament.management.entity.app.PointsTable;
import com.tournament.management.mappers.TournamentManagementMappers;
import com.tournament.management.observers.MatchResultSubject;
import com.tournament.management.observers.PointsTableObserver;
import com.tournament.management.observers.TeamStatsObserver;
import com.tournament.management.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * The points table is a leaderboard: teams must be ordered by points (desc),
 * then by net run rate (desc).
 */
@ExtendWith(MockitoExtension.class)
class PointsTableSortingTest {

    @Mock private TournamentManagementMappers mappers;
    @Mock private MatchResultRepository matchResultRepository;
    @Mock private MatchResultSubject matchResultSubject;
    @Mock private TeamStatsObserver teamStatsObserver;
    @Mock private PointsTableObserver pointsTableObserver;
    @Mock private PointsTableRepository pointsTableRepository;
    @Mock private TeamRepository teamRepository;
    @Mock private TournamentRepository tournamentRepository;
    @Mock private TeamToTournamentMappingRepository mappingRepository;

    private PointsTable row(long teamId, int points, double nrr) {
        PointsTable p = new PointsTable();
        p.setTournamentId(1L);
        p.setTeamId(teamId);
        p.setPoints(points);
        p.setNetMatchRate(nrr);
        return p;
    }

    @Test
    void leaderboardOrdersByPointsThenNetRunRateDescending() throws Exception {
        TourniManagementServiceImpl service = new TourniManagementServiceImpl(
                mappers, matchResultRepository, matchResultSubject, teamStatsObserver,
                pointsTableObserver, pointsTableRepository, teamRepository,
                tournamentRepository, mappingRepository);

        when(pointsTableRepository.findByTournamentId(1L)).thenReturn(Optional.of(List.of(
                row(1L, 4, 0.10),
                row(2L, 6, -0.20),
                row(3L, 4, 0.50)
        )));
        when(teamRepository.findTeamNameByTeamId(any())).thenReturn(Optional.of("team"));
        when(mappers.mapPointsTableToPointsTableDTO(any(), any())).thenAnswer(inv -> {
            PointsTable p = inv.getArgument(0);
            PointsTableDTO dto = new PointsTableDTO();
            dto.setTeamName("team" + p.getTeamId());
            dto.setPoints(p.getPoints());
            dto.setNetMatchRate(p.getNetMatchRate());
            return dto;
        });

        PointsTableByTournamentResponse response = service.getPointsTableByTournamentId(1L);
        var names = response.getPointsTable().stream().map(PointsTableDTO::getTeamName).toList();

        assertEquals(List.of("team2", "team3", "team1"), names);
    }
}

package com.tournament.management.observers;

import com.tournament.management.dto.AddMatchResultRequest;
import com.tournament.management.entity.app.PointsTable;
import com.tournament.management.entity.app.TeamStats;
import com.tournament.management.repository.PointsTableRepository;
import com.tournament.management.repository.TeamStatsRepository;
import com.tournament.management.utils.ApplicationConstants;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PointsTableObserverTest {

    @Mock
    private PointsTableRepository pointsTableRepository;
    @Mock
    private TeamStatsRepository teamStatsRepository;
    @InjectMocks
    private PointsTableObserver observer;

    private static final long TOURNAMENT = 1L;
    private static final long TEAM_ONE = 10L;
    private static final long TEAM_TWO = 20L;

    private PointsTable table(long teamId) {
        PointsTable p = new PointsTable();
        p.setTeamId(teamId);
        p.setTournamentId(TOURNAMENT);
        return p;
    }

    private TeamStats stats(long teamId) {
        TeamStats s = new TeamStats();
        s.setTeamId(teamId);
        s.setTournamentId(TOURNAMENT);
        s.setTotalRunsScored(100);
        s.setTotalTeamOversPlayed(20);
        s.setTotalRunsConceded(100);
        s.setTotalOversBowled(20);
        return s;
    }

    private AddMatchResultRequest request(ApplicationConstants.MatchResultStatus status, Long winnerId) {
        AddMatchResultRequest r = new AddMatchResultRequest();
        r.setTournamentId(TOURNAMENT);
        r.setTeamOneId(TEAM_ONE);
        r.setTeamTwoId(TEAM_TWO);
        r.setMatchResultStatus(status);
        r.setWinnerTeamId(winnerId);
        return r;
    }

    private List<PointsTable> stubReposAndCapture() {
        when(teamStatsRepository.findByTeamIdAndTournamentId(anyLong(), anyLong()))
                .thenAnswer(inv -> Optional.of(stats(inv.getArgument(0))));
        when(pointsTableRepository.findByTeamIdAndTournamentId(TEAM_ONE, TOURNAMENT)).thenReturn(Optional.of(table(TEAM_ONE)));
        when(pointsTableRepository.findByTeamIdAndTournamentId(TEAM_TWO, TOURNAMENT)).thenReturn(Optional.of(table(TEAM_TWO)));
        List<PointsTable> saved = new ArrayList<>();
        when(pointsTableRepository.saveAll(anyList())).thenAnswer(inv -> {
            saved.addAll(inv.getArgument(0));
            return inv.getArgument(0);
        });
        return saved;
    }

    private PointsTable team(long teamId, List<PointsTable> saved) {
        return saved.stream().filter(p -> p.getTeamId() == teamId).findFirst().orElseThrow();
    }

    @Test
    void winAwardsTwoPointsToWinnerAndZeroToLoser() throws Exception {
        List<PointsTable> saved = stubReposAndCapture();

        observer.update(request(ApplicationConstants.MatchResultStatus.COMPLETED, TEAM_ONE));

        PointsTable winner = team(TEAM_ONE, saved);
        PointsTable loser = team(TEAM_TWO, saved);
        assertEquals(2, winner.getPoints());
        assertEquals(1, winner.getWon());
        assertEquals(1, winner.getPlayed());
        assertEquals(0, loser.getPoints());
        assertEquals(1, loser.getLost());
    }

    @Test
    void tieAwardsOnePointToEachTeam() throws Exception {
        List<PointsTable> saved = stubReposAndCapture();

        observer.update(request(ApplicationConstants.MatchResultStatus.TIED, null));

        assertEquals(1, team(TEAM_ONE, saved).getPoints());
        assertEquals(1, team(TEAM_TWO, saved).getPoints());
        assertEquals(1, team(TEAM_ONE, saved).getTied());
    }

    @Test
    void noResultAwardsNoPoints() throws Exception {
        List<PointsTable> saved = stubReposAndCapture();

        observer.update(request(ApplicationConstants.MatchResultStatus.NO_RESULT, null));

        assertEquals(0, team(TEAM_ONE, saved).getPoints());
        assertEquals(0, team(TEAM_TWO, saved).getPoints());
        assertEquals(1, team(TEAM_ONE, saved).getNoResult());
        assertEquals(1, team(TEAM_ONE, saved).getPlayed());
    }
}

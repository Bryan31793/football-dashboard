package com.app.dashboard.infrastructure.api.mapper;

import com.app.dashboard.infrastructure.api.dto.TeamStatisticsDTO;
//import com.app.dashboard.infrastructure.api.dto.TeamStatisticsDTO;
import com.app.dashboard.infrastructure.api.dto.TeamStatisticsDTO.ResponseDto.FixturesDto;
import com.app.dashboard.infrastructure.api.dto.TeamStatisticsDTO.ResponseDto.TeamDto;
import com.app.dashboard.infrastructure.api.dto.TeamStatisticsDTO.ResponseDto.FixturesDto.StatBlockDto;
//import com.app.dashboard.infrastructure.api.dto.TeamStatisticsDTO.ResponseDto.GoalsDto;
import com.app.dashboard.infrastructure.api.dto.TeamStatisticsDTO.ResponseDto.GoalsDto.ForDto;
import com.app.dashboard.infrastructure.api.dto.TeamStatisticsDTO.ResponseDto.GoalsDto.ForDto.StatBlockDoubleDto;
import com.app.dashboard.domain.model.team.Team;
import com.app.dashboard.domain.model.teamStatistics.TeamStatisticsRoot;
import com.app.dashboard.domain.model.teamStatistics.components.FixturesStats;
import com.app.dashboard.domain.model.teamStatistics.components.GoalsStats;
import com.app.dashboard.domain.model.teamStatistics.components.StatBlock;

public class TeamStatisticsMapper {
    
    //maps TeamStatisticsDTO to TeamStatisticsRoot
    public TeamStatisticsRoot map(TeamStatisticsDTO dto) {
        Team team = toDomain(dto.getResponse().getTeam());
        FixturesStats fixturesStats = toDomain(dto.getResponse().getFixtures());
        GoalsStats goalsStats = toDomain(dto.getResponse().getGoals().getFor());

        return new TeamStatisticsRoot(team, fixturesStats, goalsStats);
    }

    //maps TeamDto to Team
    private Team toDomain(TeamDto dto) {
        if(dto == null) {
            throw new IllegalArgumentException("DTO cannot be null");
        }

        return new Team(dto.getId(), dto.getName(), dto.getLogo());
    }

    //maps FixturesDto to FixturesStats
    private FixturesStats toDomain(FixturesDto dto) {
        if(dto == null) {
            throw new IllegalArgumentException("DTO cannot be null");
        }

        StatBlock<Integer> played = dtoToStatBlock(dto.getPlayed());
        StatBlock<Integer> wins = dtoToStatBlock(dto.getWins());
        StatBlock<Integer> draws = dtoToStatBlock(dto.getDraws());
        StatBlock<Integer> loses = dtoToStatBlock(dto.getLoses());

        return new FixturesStats(played, wins, draws, loses);
    }

    //maps ForDto to GoalsStats
    private GoalsStats toDomain(ForDto dto) {
        if(dto == null) {
            throw new IllegalArgumentException("DTO cannot be null");
        }

        StatBlock<Integer> total = dtoToStatBlock(dto.getTotal());
        StatBlock<Double> average = dtoToStatBlock(dto.getAverage());

        return new GoalsStats(total, average);
    }

    //converts StatBlockDto to StatBlock<Integer>
    private StatBlock<Integer> dtoToStatBlock(StatBlockDto statDto) {
        if(statDto == null) {
            throw new IllegalArgumentException("DTO cannot be null");
        }

        return new StatBlock<Integer>(statDto.getHome(), statDto.getAway(), statDto.getTotal());
    }

    //converts StatBlockDto to StatBlock<Double>
    private StatBlock<Double> dtoToStatBlock(StatBlockDoubleDto statDto) {
        if(statDto == null) {
            throw new IllegalArgumentException("DTO cannot be null");
        }

        return new StatBlock<Double>(statDto.getHome(), statDto.getAway(), statDto.getTotal());
    }
}

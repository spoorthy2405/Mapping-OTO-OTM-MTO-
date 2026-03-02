package org.hartford.mappingdemo.service;

import org.hartford.mappingdemo.model.Player;
import org.hartford.mappingdemo.model.Team;
import org.hartford.mappingdemo.repository.PlayerRepository;
import org.hartford.mappingdemo.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class PlayerService {
    @Autowired
    PlayerRepository playerRepository;
    TeamRepository teamRepository;
    public List<Player> findAll(){
        return playerRepository.findAll();
    }

    public Player findById(Long id){
        return playerRepository.findById(id).orElseThrow(()-> new RuntimeException("Invalid Id"));
    }



    public Player addPlayer(Player player){

        Long teamId = player.getTeam().getId();

        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        player.setTeam(team);

        return playerRepository.save(player);
    }
}

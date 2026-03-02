package org.hartford.mappingdemo.service;

import org.hartford.mappingdemo.model.Team;
import org.hartford.mappingdemo.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class TeamService {
    @Autowired
    TeamRepository teamRepository;
    public List<Team> findAll(){
        return teamRepository.findAll();
    }

    public Team addTeam(@RequestBody Team team){
        return teamRepository.save(team);
    }

    public Team findById(Long id){
        return teamRepository.findById(id).orElseThrow(()-> new RuntimeException("Invalid Id"));
    }
}

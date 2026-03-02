package org.hartford.mappingdemo.controller;


import org.hartford.mappingdemo.model.Team;
import org.hartford.mappingdemo.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/team")
public class TeamController {
    @Autowired
    TeamService teamService;
    @PostMapping
    public Team addTeam(@RequestBody Team team){
        return teamService.addTeam(team);
    }

    @GetMapping
    public List<Team> findAll(){
        return teamService.findAll();
    }

    @GetMapping("{id}")
    public Team findByID(@PathVariable Long id){
        return teamService.findById(id);
    }
}

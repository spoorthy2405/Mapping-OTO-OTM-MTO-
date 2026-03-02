package org.hartford.mappingdemo.controller;

import org.hartford.mappingdemo.model.Player;
import org.hartford.mappingdemo.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/player")
public class PlayerController {
    @Autowired
    PlayerService playerService;

    @PostMapping
    public Player addPlayer(@RequestBody Player player){
        return playerService.addPlayer(player);
    }

    @GetMapping
    public List<Player> findAll()
    {
        return playerService.findAll();
    }

    @GetMapping("{id}")
    public Player findById(@PathVariable Long id){
        return playerService.findById(id);
    }
}

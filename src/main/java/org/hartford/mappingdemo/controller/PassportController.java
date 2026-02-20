package org.hartford.mappingdemo.controller;

import org.hartford.mappingdemo.model.Passport;
import org.hartford.mappingdemo.model.Person;
import org.hartford.mappingdemo.service.PassportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/passport")
public class PassportController {
    @Autowired
    PassportService passportService;

    @PostMapping
    public Passport addPassport(@RequestBody Passport passport) {
        Person p=passport.getPerson();
        return passportService.addPassport(passport);
    }

    @GetMapping
    public List<Passport> getAll() {
        return passportService.findAll();
    }


    @GetMapping("{id}")
    public Passport getById(@PathVariable Long id) {
        return passportService.findById(id);
    }

    @GetMapping("/p/{id}")
        public Person getPersonByPassId (@PathVariable Long id){
            return passportService.getPersonByPassportId(id);
        }
        @GetMapping("/bind/{passportId}/{personId}")
    public Passport bindPersonToPassport(@PathVariable Long passportId,@PathVariable Long personId){
            return passportService.bindPersonToPassport(passportId,personId);


    }

    @DeleteMapping("/{id}")
    public String deletePassport(@PathVariable Long id){
        passportService.deletePassport(id);
        return "Passport deleted successfully";
    }
}

package org.hartford.mappingdemo.controller;


import org.hartford.mappingdemo.model.Passport;
import org.hartford.mappingdemo.model.Person;
import org.hartford.mappingdemo.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController {
    @Autowired
    PersonService personService;

    @PostMapping
    public Person addPerson(@RequestBody Person person){
        Passport p=person.getPassport();
        return personService.addPerson(person);
    }

    @GetMapping("id")
    public Person getById(Long id){
        return personService.findById(id);
    }

    @GetMapping
    public List<Person> getAll()
    {
        return personService.getAll();
    }

    @GetMapping("/p/{id}")
    public Passport getPassportByPersonId(@PathVariable Long id){
        return personService.getPassportByPersonId(id);
    }

    @GetMapping("/bind/{personId}/{passportId}")
    public Person bindPassportToPerson(@PathVariable Long personId, @PathVariable Long passportId){
        return personService.bindPassportToPerson(personId,passportId);
    }

    @DeleteMapping("/{id}")
    public String deletePerson(@PathVariable Long id){
        personService.deletePerson(id);
        return "Person deleted successfully";
    }


}

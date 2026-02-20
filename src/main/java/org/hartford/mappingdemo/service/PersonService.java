package org.hartford.mappingdemo.service;

import org.hartford.mappingdemo.model.Passport;
import org.hartford.mappingdemo.model.Person;
import org.hartford.mappingdemo.repository.PassportRepository;
import org.hartford.mappingdemo.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PersonService {
    @Autowired
    private PassportRepository passportRepository;
    @Autowired
    private PersonRepository personRepository;
    public List<Person> getAll(){
        return personRepository.findAll();

    }
    public Person addPerson(Person person){
        return personRepository.save(person);
    }
    public Person findById(Long id){
        return personRepository.findById(id).orElseThrow(()-> new RuntimeException("Invalid Id"));
    }
    public Passport getPassportByPersonId(Long id){
        Person person=personRepository.findById(id).orElseThrow(()-> new RuntimeException("Invalid Id"));
        return person.getPassport();
    }
    public Person bindPassportToPerson(Long personId,Long passportId){
        Person person=personRepository.findById(personId).orElseThrow(()-> new RuntimeException("Invalid Id"));
        Passport passport=passportRepository.findById(passportId).orElseThrow(()-> new RuntimeException("Invalid Id"));
        person.setPassport(passport);
        return personRepository.save(person);

    }

    public void deletePerson(Long id){
        Person person = personRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invalid id"));

        personRepository.delete(person);
    }

}

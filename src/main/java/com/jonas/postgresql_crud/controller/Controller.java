package com.jonas.postgresql_crud.controller;

import com.jonas.postgresql_crud.model.Person;
import com.jonas.postgresql_crud.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class Controller {

    private final PersonRepository personRepository;

    @GetMapping("/")
    public String home() {
        return "Hello World";
    }

    @GetMapping("/person")
    public List<Person> getPeople() {
        return personRepository.findAll();
    }

    @PostMapping("/person")
    public Person createPerson(@RequestBody Person person) {
        return personRepository.save(person);
    }

}

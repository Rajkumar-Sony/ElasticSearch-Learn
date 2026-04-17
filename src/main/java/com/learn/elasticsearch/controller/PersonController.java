package com.learn.elasticsearch.controller;

import com.learn.elasticsearch.dto.PersonDTO;
import com.learn.elasticsearch.service.PersonService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/person")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @PostMapping
    public void save(@RequestBody final PersonDTO personDTO) {
        personService.save(personDTO);
    }
}

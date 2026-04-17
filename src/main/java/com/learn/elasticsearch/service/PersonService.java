package com.learn.elasticsearch.service;

import com.learn.elasticsearch.dto.PersonDTO;
import com.learn.elasticsearch.mapper.PersonMapper;
import com.learn.elasticsearch.model.PersonDocument;
import com.learn.elasticsearch.repository.PersonRepository;
import org.springframework.stereotype.Service;

@Service
public class PersonService {

    private final PersonRepository personRepository;
    private final PersonMapper personMapper;

    public PersonService(PersonRepository personRepository, PersonMapper personMapper) {
        this.personRepository = personRepository;
        this.personMapper = personMapper;
    }

    public void save(final PersonDTO personDTO) {
        final PersonDocument personDocument = personMapper.toDocument(personDTO);
        if (personDocument == null) {
            return;
        }
        personRepository.save(personDocument);
    }
}

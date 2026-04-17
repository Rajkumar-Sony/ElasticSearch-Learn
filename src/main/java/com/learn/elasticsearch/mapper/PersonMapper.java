package com.learn.elasticsearch.mapper;

import com.learn.elasticsearch.dto.PersonDTO;
import com.learn.elasticsearch.model.PersonDocument;
import org.springframework.stereotype.Component;

@Component
public class PersonMapper {

    public PersonDocument toDocument(final PersonDTO personDTO) {
        if (personDTO == null) {
            return null;
        }
        final PersonDocument personDocument = new PersonDocument();
        personDocument.setId(personDTO.getId());
        personDocument.setName(personDTO.getName());

        return personDocument;
    }
}

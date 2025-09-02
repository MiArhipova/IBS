package by.ibs.ws.personMicroservice.service;

import by.ibs.ws.personMicroservice.service.dto.CreatePersonDto;

public interface PersonService {
    void createPerson(CreatePersonDto createPersonDto);
}

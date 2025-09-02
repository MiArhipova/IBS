package by.ibs.ws.personMicroservice.controller;
import by.ibs.ws.personMicroservice.service.PersonService;
import by.ibs.ws.personMicroservice.service.dto.CreatePersonDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/person")
public class PersonController {

    private PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }



    @PostMapping
    public ResponseEntity<CreatePersonDto> createPerson(@RequestBody CreatePersonDto createPersonDto){

        createPersonDto.setAge(96);
        createPersonDto.getMother().setAge(96);
        personService.createPerson(createPersonDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createPersonDto);
    }

}

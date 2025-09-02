package by.ibs.ws.personMicroservice.service;

import by.ibs.ws.personMicroservice.service.dto.CreatePersonDto;
import by.ibs.ws.personMicroservice.service.event.PersonCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;



@Service
public class PersonServiceImpl implements PersonService{

    private KafkaTemplate<String,PersonCreatedEvent> kafkaTemplate;
    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    public PersonServiceImpl(KafkaTemplate<String, PersonCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void createPerson(CreatePersonDto createPersonDto) {


        PersonCreatedEvent personCreatedEvent = new PersonCreatedEvent(createPersonDto.getName(),
                createPersonDto.getAge(),createPersonDto.getMother(),createPersonDto.getChildren(),
                createPersonDto.getMarried(), createPersonDto.getDog());

        CompletableFuture<SendResult<String, PersonCreatedEvent>> future = kafkaTemplate
                .send("person-created-events-topic", null, personCreatedEvent);

        future.whenComplete((result, exception) -> {
            if(exception != null){
                LOGGER.error("Failed to send message:{}", exception.getMessage());
            }else{
                LOGGER.info("Message sent successfully:{}", result.getRecordMetadata());
            }
        });
    }
}




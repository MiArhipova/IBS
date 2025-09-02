package by.ibs.ws.personMicroservice.service.event;



import by.ibs.ws.personMicroservice.service.dto.Mother;

import java.util.List;

public class PersonCreatedEvent {

    private String name;
    private Integer age;
    private Mother mother;
    private List<String> children;
    private Boolean married;
    private String dog;

    public PersonCreatedEvent() {
    }

    public PersonCreatedEvent( String name, Integer age, Mother mother, List<String> children, Boolean married, String dog) {

        this.name = name;
        this.age = age;
        this.mother = mother;
        this.children = children;
        this.married = married;
        this.dog = dog;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Mother getMother() {
        return mother;
    }

    public void setMother(Mother mother) {
        this.mother = mother;
    }

    public List<String> getChildren() {
        return children;
    }

    public void setChildren(List<String> children) {
        this.children = children;
    }

    public Boolean getMarried() {
        return married;
    }

    public void setMarried(Boolean married) {
        this.married = married;
    }

    public String getDog() {
        return dog;
    }

    public void setDog(String dog) {
        this.dog = dog;
    }
}


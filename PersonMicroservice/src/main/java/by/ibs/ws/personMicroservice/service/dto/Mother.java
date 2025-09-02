package by.ibs.ws.personMicroservice.service.dto;

public class Mother {
    private String name;
    private int age;

    public Mother(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Геттеры и сеттеры
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}

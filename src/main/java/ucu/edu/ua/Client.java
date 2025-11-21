package ucu.edu.ua;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Client {
    private static int counter = 0;

    private int id;
    private String name;
    private int age;
    private Gender sex;

    public Client(String name, int age, Gender sex, String email) {
        this.id = counter++;
        this.name = name;
        this.age = age;
        this.sex = sex;

    }
}
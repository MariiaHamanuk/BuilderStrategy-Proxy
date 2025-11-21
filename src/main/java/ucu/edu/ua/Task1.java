package ucu.edu.ua;

public class Task1 {
    public static void main(String[] args) {
        User user = User.builder()
                .name("Olesya")
                .age(15)
                .gender(Gender.FEMALE)
                .weight(45.0)
                .height(150.0)
                .occupation("Student")
                .occupation("Homeless")
                .build();

        System.out.println(user);


        User partial = User.builder()
                .name("Olesya2")
                .gender(Gender.FEMALE)
                .build();

        System.out.println(partial);
    }
}
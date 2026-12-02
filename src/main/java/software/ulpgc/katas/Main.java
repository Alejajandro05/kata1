package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person lucia = new Person("Lucía", LocalDate.of(2005, 10, 24));
        System.out.println(lucia);
        System.out.println(lucia.name() + " tiene " + lucia.age() + " años.");
    }
}
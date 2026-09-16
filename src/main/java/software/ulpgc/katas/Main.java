package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    static void main() {
        Person lucia = new Person("Lucía", LocalDate.of(2005,10,24 ));
        System.out.println(lucia.age());
    }
}

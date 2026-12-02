package software.ulpgc.katas;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Alejandro", List.of(7.5, 8.0, 6.5));
        System.out.println(student);
        System.out.printf("%s tiene una media de %.2f (%s)%n",
                student.getName(),
                student.calculateAverage(),
                student.isPassed() ? "Aprobado" : "Suspenso");
    }
}
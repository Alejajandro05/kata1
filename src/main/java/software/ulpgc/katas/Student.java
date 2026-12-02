package software.ulpgc.katas;

import java.util.List;

public class Student {
    private final String name;
    private final List<Double> grades;

    public Student(String name, List<Double> grades) {
        this.name = name;
        this.grades = List.copyOf(grades);
    }

    public String getName() {
        return name;
    }

    public List<Double> getGrades() {
        return grades;
    }

    public double calculateAverage() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }

    public boolean isPassed() {
        return calculateAverage() >= 5.0;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", grades=" + grades +
                ", average=" + String.format("%.2f", calculateAverage()) +
                ", passed=" + isPassed() +
                '}';
    }
}
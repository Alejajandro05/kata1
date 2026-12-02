package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Task pendingTask = new Task("Grabar vídeo de Kata 1", LocalDate.now().plusDays(2));
        Task overdueTask = new Task("Configurar ramas de Git", LocalDate.now().minusDays(1));
        Task doneTask = new Task("Instalar IntelliJ y JDK", LocalDate.now().minusDays(5));
        doneTask.markAsCompleted();

        System.out.println(pendingTask);
        System.out.println(overdueTask);
        System.out.println(doneTask);
    }
}
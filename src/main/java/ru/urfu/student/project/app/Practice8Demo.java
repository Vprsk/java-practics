package ru.urfu.student.project.app;

import ru.urfu.student.project.service.BMIAssessmentService;

/**
 * Точка входа для приложения калькулятора ИМТ (практики 7 и 8).
 * Инициализирует сервис и запускает консольный интерфейс.
 */
public class Practice8Demo {

    public static void main(String[] args) {
        System.out.println("=== ПРАКТИКА 8: JSON-персистентность через Jackson ===");
        BMIAssessmentService service = new BMIAssessmentService();
        ConsoleUI ui = new ConsoleUI(service);
        ui.run();
    }
}

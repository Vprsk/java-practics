package ru.urfu.student.project.app;

import ru.urfu.student.project.exception.BiologicallyImpossibleBMIException;
import ru.urfu.student.project.model.BMICalculator;
import ru.urfu.student.project.model.ImperialBMICalculator;
import ru.urfu.student.project.model.MetricBMICalculator;
import ru.urfu.student.project.service.BMIAssessmentService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleUI {

    private static final int MIN_WEIGHT_KG = 1;
    private static final int MAX_WEIGHT_KG = 300;
    private static final double MIN_HEIGHT_M = 0.5;
    private static final double MAX_HEIGHT_M = 2.5;

    private final BMIAssessmentService service;
    private final Scanner scanner;

    public ConsoleUI(BMIAssessmentService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        boolean exit = false;
        while (!exit) {
            printMenu();
            int choice = readInt("Выберите пункт: ", 1, 4);

            switch (choice) {
                case 1 -> addAssessmentInteractive();
                case 2 -> printCurrentReport();
                case 3 -> searchByNameInteractive();
                case 4 -> {
                    exit = true;
                    System.out.println("До свидания!");
                }
                default -> System.out.println("Неизвестный пункт меню.");
            }
        }

        scanner.close();
    }

    private void printMenu() {
        System.out.println("\n===== КАЛЬКУЛЯТОР ИМТ =====");
        System.out.println("1. Добавить оценку ИМТ");
        System.out.println("2. Показать отчёт по всем оценкам");
        System.out.println("3. Найти оценку по имени");
        System.out.println("4. Выход");
    }

    private void addAssessmentInteractive() {
        System.out.println("\n--- Добавление оценки ИМТ ---");

        String name = readNonEmptyString("Введите имя: ");

        System.out.println("Выберите систему измерения:");
        System.out.println("1. Метрическая (кг, м)");
        System.out.println("2. Имперская (фунты, дюймы)");
        int system = readInt("Выбор: ", 1, 2);

        BMICalculator calculator;
        if (system == 1) {
            double weightKg = readPositiveDouble("Вес (кг): ", MIN_WEIGHT_KG, MAX_WEIGHT_KG);
            double heightM = readPositiveDouble("Рост (м): ", MIN_HEIGHT_M, MAX_HEIGHT_M);
            calculator = new MetricBMICalculator(weightKg, heightM);
        } else {
            double weightLb = readPositiveDouble("Вес (фунты): ", MIN_WEIGHT_KG, MAX_WEIGHT_KG);
            double heightIn = readPositiveDouble("Рост (дюймы): ", MIN_HEIGHT_M * 39.37, MAX_HEIGHT_M * 39.37);
            calculator = new ImperialBMICalculator(weightLb, heightIn);
        }

        try {
            var assessment = service.assess(name, calculator);
            System.out.println("Оценка добавлена: " + assessment.summary());
        } catch (BiologicallyImpossibleBMIException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
        }
    }

    private void printCurrentReport() {
        var assessments = service.getAssessments();
        if (assessments.isEmpty()) {
            System.out.println("Нет данных для отчёта.");
            return;
        }
        service.printReport(new java.util.ArrayList<>(assessments));
    }

    private void searchByNameInteractive() {
        String name = readNonEmptyString("Введите имя для поиска: ");
        try {
            var found = service.findAssessmentByName(name);
            System.out.println("Найдено: " + found.summary());
        } catch (ru.urfu.student.project.exception.PatientNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                if (value < min || value > max) {
                    System.out.printf("Ошибка: введите число от %d до %d.%n", min, max);
                    continue;
                }
                return value;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Ошибка: введите целое число.");
            }
        }
    }

    private double readPositiveDouble(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine();
                if (value < min || value > max) {
                    System.out.printf("Ошибка: значение должно быть в диапазоне [%.2f, %.2f].%n", min, max);
                    continue;
                }
                return value;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Ошибка: введите число.");
            }
        }
    }

    private String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine();
            if (value == null || value.isBlank()) {
                System.out.println("Ошибка: строка не может быть пустой.");
                continue;
            }
            return value.trim();
        }
    }
}

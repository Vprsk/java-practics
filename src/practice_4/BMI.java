package practice_4;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BMI extends HealthMetric implements HealthCalculatable {
    private double height;
    private double weight;

    public BMI(double height, double weight) {
        super("ИМТ", weight / (height * height));
        this.height = height;
        this.weight = weight;
    }

    @Override
    public String getStatus() {
        return getCategory();
    }

    @Override
    public void calculate() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            showMenu(scanner);

            int choice = readMenuChoice(scanner);

            if (choice == 1) {
                double[] parameters = readParameters(scanner);
                double bmi = calculateBmi(parameters);
                printResult(bmi);
            } else if (choice == 2) {
                printProgramInfo();
            } else if (choice == 3) {
                printDeveloperInfo();
            } else if (choice == 4) {
                System.out.println("Выход из программы.");
                break;
            }
        }

        scanner.close();
    }

    private void showMenu(Scanner scanner) {
        System.out.println("\nКалькулятор ИМТ");
        System.out.println("1. Выполнить расчёт");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
        System.out.print("Выберите пункт: ");
    }

    private int readMenuChoice(Scanner scanner) {
        while (true) {
            try {
                int choice = scanner.nextInt();

                if (choice >= 1 && choice <= 4) {
                    return choice;
                }

                System.out.print("Ошибка: введите число от 1 до 4: ");
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.print("Ошибка: введите число от 1 до 4: ");
            }
        }
    }

    private double[] readParameters(Scanner scanner) {
        double[] parameters = new double[2];

        parameters[0] = readPositiveDouble(scanner, "Введите вес в кг: ");
        parameters[1] = readPositiveDouble(scanner, "Введите рост в метрах: ");

        return parameters;
    }

    private double readPositiveDouble(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);

            try {
                double value = scanner.nextDouble();

                if (value > 0) {
                    return value;
                }

                System.out.println("Ошибка: значение должно быть больше нуля.");
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Ошибка: введите число.");
            }
        }
    }

    private double calculateBmi(double[] parameters) {
        double weight = parameters[0];
        double height = parameters[1];

        return weight / (height * height);
    }

    private void printResult(double bmi) {
        System.out.printf("Ваш ИМТ: %.2f%n", bmi);
        System.out.println("Категория: " + getBmiCategory(bmi));
    }

    private String getBmiCategory(double bmi) {
        if (bmi < 18.5) {
            return "Недостаточный вес";
        } else if (bmi < 25) {
            return "Нормальный вес";
        } else if (bmi < 30) {
            return "Избыточный вес";
        } else {
            return "Ожирение";
        }
    }

    private void printProgramInfo() {
        System.out.println("\nПрограмма вычисляет ИМТ по формуле: вес (кг) / рост^2 (м^2).");
    }

    private void printDeveloperInfo() {
        System.out.println("\nРазработчик: Елькин Олег");
    }

    public String getCategory() {
        double v = getValue();
        return v < 18.5 ? "Недостаточный вес" : v < 25 ? "Норма" : v < 30 ? "Избыточный вес" : "Ожирение";
    }

    public String getInfo() {
        return super.getInfo() + " (" + getCategory() + ")";
    }

    public String toString() {
        return "BMI{рост=" + height + ", вес=" + weight + ", ИМТ=" + String.format("%.2f", getValue()) + "}";
    }
}
package practice_6;

import practice_5.BMICalculator;
import practice_5.ImperialBMICalculator;
import practice_5.MetricBMICalculator;

import java.util.ArrayList;
import java.util.List;

/**
 * Сервисный класс для рабочих сценариев оценки ИМТ.
 * Демонстрирует использование перечисления BMICategory и записи BMIAssessment
 * не просто в main, а в бизнес-логике приложения.
 */
public class BMIAssessmentService {

    /**
     * Проводит оценку ИМТ для человека на основе данных калькулятора.
     * Создаёт неизменяемую запись BMIAssessment.
     */
    public BMIAssessment assess(String personName, BMICalculator calculator) {
        double bmi = calculator.calculateBMI();
        BMICategory category = BMICategory.of(bmi);
        return new BMIAssessment(personName, calculator.getWeight(), calculator.getHeight(), bmi, category);
    }

    /**
     * Возвращает рекомендацию на основе категории.
     * Перечисление используется в switch-выражении — осмысленном сценарии проекта.
     */
    public String getRecommendation(BMICategory category) {
        return switch (category) {
            case UNDERWEIGHT ->
                    "Необходимо увеличить калорийность питания и обратиться к нутрициологу";
            case NORMAL ->
                    "Поддерживайте сбалансированное питание и регулярную физическую активность";
            case OVERWEIGHT ->
                    "Рекомендуется дефицит калорий и умеренные физические нагрузки";
            case OBESE ->
                    "Обязательна консультация диетолога и лечащего врача";
        };
    }

    /**
     * Выводит отчёт по списку оценок.
     * Используется сортировка через Comparable, реализованный в записи BMIAssessment.
     * Перечисление и запись используются в рабочем цикле.
     */
    public void printReport(List<BMIAssessment> assessments) {
        // сортировка стандартными средствами Java благодаря интерфейсу Comparable в записи
        assessments.sort(null);

        System.out.println("=== Отчёт по оценке ИМТ (отсортировано по возрастанию ИМТ) ===");
        for (BMIAssessment a : assessments) {
            System.out.println(a.summary());
            System.out.println("  Совет: " + getRecommendation(a.category()));
            System.out.println();
        }
    }

    /**
     * Формирует тестовый набор данных с использованием калькуляторов из практики 5.
     */
    public List<BMIAssessment> createSampleData() {
        List<BMIAssessment> list = new ArrayList<>();
        list.add(assess("Иванов", new MetricBMICalculator(70.0, 1.75)));
        list.add(assess("Петрова", new MetricBMICalculator(50.0, 1.60)));
        list.add(assess("Сидоров", new MetricBMICalculator(90.0, 1.70)));
        list.add(assess("Козлова", new ImperialBMICalculator(154.0, 69.0)));
        list.add(assess("Новиков", new ImperialBMICalculator(198.0, 67.0)));
        return list;
    }
}
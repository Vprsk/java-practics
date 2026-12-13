package ru.urfu.student.project.service;

import ru.urfu.student.project.exception.BiologicallyImpossibleBMIException;
import ru.urfu.student.project.exception.PatientNotFoundException;
import ru.urfu.student.project.model.BMIAssessment;
import ru.urfu.student.project.model.BMICalculator;
import ru.urfu.student.project.model.BMICategory;
import ru.urfu.student.project.model.ImperialBMICalculator;
import ru.urfu.student.project.model.MetricBMICalculator;
import ru.urfu.student.project.persistence.BMIPersistenceService;

import java.util.ArrayList;
import java.util.List;

/**
 * Сервисный класс для рабочих сценариев оценки ИМТ.
 * Демонстрирует использование перечисления BMICategory и записи BMIAssessment
 * в бизнес-логике приложения, а также работу со стандартными и собственными исключениями.
 * Данные персистентны: загружаются из JSON при запуске и сохраняются после каждого изменения.
 */
public class BMIAssessmentService {

    private final List<BMIAssessment> assessments;
    private final BMIPersistenceService persistence;

    public BMIAssessmentService() {
        this.persistence = new BMIPersistenceService();
        this.assessments = persistence.load();
        System.out.println("[Персистентность] Загружено оценок из файла: " + assessments.size());
    }

    /**
     * Проводит оценку ИМТ для человека на основе данных калькулятора.
     * Создаёт неизменяемую запись BMIAssessment, добавляет её в реестр
     * и сохраняет обновлённый список в JSON-файл.
     *
     * @param personName имя человека (не null, не пустое)
     * @param calculator калькулятор ИМТ (не null)
     * @return запись BMIAssessment
     * @throws NullPointerException        если personName или calculator равен null
     * @throws IllegalArgumentException    если personName пустая строка
     * @throws BiologicallyImpossibleBMIException если расчётный ИМТ выходит за
     *         биологически возможные пределы (меньше 5 или больше 80)
     */
    public BMIAssessment assess(String personName, BMICalculator calculator) {
        if (personName == null) {
            throw new NullPointerException("Имя человека не может быть null");
        }
        if (personName.isBlank()) {
            throw new IllegalArgumentException("Имя человека не может быть пустым");
        }
        if (calculator == null) {
            throw new NullPointerException("Калькулятор ИМТ не может быть null");
        }

        double bmi = calculator.calculateBMI();

        if (bmi < 5.0 || bmi > 80.0) {
            throw new BiologicallyImpossibleBMIException(
                    "Рассчитанный ИМТ = " + String.format("%.2f", bmi)
                            + " выходит за биологически возможные пределы (5.0 - 80.0). "
                            + "Проверьте введённые вес и рост.");
        }

        BMICategory category = BMICategory.of(bmi);
        BMIAssessment assessment = new BMIAssessment(
                personName, calculator.getWeight(), calculator.getHeight(), bmi, category);
        assessments.add(assessment);

        // Сохраняем после каждого изменения
        persistence.save(assessments);

        return assessment;
    }

    /**
     * Возвращает рекомендацию на основе категории.
     * Перечисление используется в switch-выражении.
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
     * Находит оценку по имени человека.
     *
     * @param personName имя для поиска
     * @return найденная BMIAssessment
     * @throws PatientNotFoundException если пациент с таким именем не найден
     */
    public BMIAssessment findAssessmentByName(String personName) throws PatientNotFoundException {
        if (personName == null) {
            throw new NullPointerException("Имя для поиска не может быть null");
        }
        for (BMIAssessment a : assessments) {
            if (a.personName().equalsIgnoreCase(personName)) {
                return a;
            }
        }
        throw new PatientNotFoundException("Пациент с именем '" + personName + "' не найден в реестре оценок");
    }

    /**
     * Выводит отчёт по списку оценок.
     * Используется сортировка через Comparable, реализованный в записи BMIAssessment.
     */
    public void printReport(List<BMIAssessment> list) {
        list.sort(null);
        System.out.println("=== Отчёт по оценке ИМТ (отсортировано по возрастанию ИМТ) ===");
        for (BMIAssessment a : list) {
            System.out.println(a.summary());
            System.out.println("  Совет: " + getRecommendation(a.category()));
            System.out.println();
        }
    }

    /**
     * Формирует тестовый набор данных с использованием калькуляторов.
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

    public List<BMIAssessment> getAssessments() {
        return List.copyOf(assessments);
    }
}
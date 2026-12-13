package practice_6;

import java.util.List;

/**
 * Точка входа для практики 6.
 * Демонстрация вынесена в сервисный класс, main лишь инициирует рабочий сценарий.
 */
public class Practice6Demo {

    public static void main(String[] args) {
        BMIAssessmentService service = new BMIAssessmentService();
        List<BMIAssessment> assessments = service.createSampleData();
        service.printReport(assessments);
    }
}
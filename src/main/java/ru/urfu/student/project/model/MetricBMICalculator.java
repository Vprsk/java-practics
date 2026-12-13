package ru.urfu.student.project.model;

/**
 * Конкретный калькулятор ИМТ для метрической системы (вес в кг, рост в метрах).
 * Формула: ИМТ = вес / (рост * рост)
 */
public class MetricBMICalculator extends BMICalculator {

    public MetricBMICalculator(double weightKg, double heightMeters) {
        super(weightKg, heightMeters);
    }

    @Override
    public double calculateBMI() {
        return weight / (height * height);
    }

    @Override
    public String getCategory() {
        double bmi = calculateBMI();
        if (bmi < 18.5) {
            return "Недостаточный вес";
        } else if (bmi < 25) {
            return "Норма";
        } else if (bmi < 30) {
            return "Избыточный вес";
        } else {
            return "Ожирение";
        }
    }

    @Override
    public String toString() {
        return String.format("MetricBMICalculator[вес=%.2f кг, рост=%.2f м, ИМТ=%.2f, категория=%s]",
                weight, height, calculateBMI(), getCategory());
    }
}
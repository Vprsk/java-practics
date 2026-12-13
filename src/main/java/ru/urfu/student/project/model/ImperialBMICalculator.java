package ru.urfu.student.project.model;

/**
 * Конкретный калькулятор ИМТ для имперской системы (вес в фунтах, рост в дюймах).
 * Формула: ИМТ = (вес * 703) / (рост * рост)
 */
public class ImperialBMICalculator extends BMICalculator {

    public ImperialBMICalculator(double weightPounds, double heightInches) {
        super(weightPounds, heightInches);
    }

    @Override
    public double calculateBMI() {
        return (weight * 703) / (height * height);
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
        return String.format("ImperialBMICalculator[вес=%.2f фунт, рост=%.2f дюйм, ИМТ=%.2f, категория=%s]",
                weight, height, calculateBMI(), getCategory());
    }
}
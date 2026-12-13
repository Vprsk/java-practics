package practice_6;

/**
 * Перечисление категорий индекса массы тела (BMI).
 * Предметная область содержит конечный набор допустимых вариантов классификации ИМТ,
 * поэтому реализовано в виде enum с дополнительным полем recommendations (совет/рекомендация).
 */
public enum BMICategory {
    UNDERWEIGHT(0.0, 18.5, "Недостаточный вес", "Рекомендуется набор массы тела"),
    NORMAL(18.5, 25.0, "Норма", "Поддерживайте текущий вес"),
    OVERWEIGHT(25.0, 30.0, "Избыточный вес", "Рекомендуется снижение веса"),
    OBESE(30.0, Double.POSITIVE_INFINITY, "Ожирение", "Обратитесь к врачу");

    private final double min;
    private final double max;
    private final String label;
    private final String advice; // дополнительное поле

    BMICategory(double min, double max, String label, String advice) {
        this.min = min;
        this.max = max;
        this.label = label;
        this.advice = advice;
    }

    public boolean matches(double bmi) {
        return bmi >= min && bmi < max;
    }

    public String getLabel() {
        return label;
    }

    public String getAdvice() {
        return advice;
    }

    public static BMICategory of(double bmi) {
        for (BMICategory cat : values()) {
            if (cat.matches(bmi)) {
                return cat;
            }
        }
        return OBESE;
    }
}
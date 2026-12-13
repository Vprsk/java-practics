package practice_6;

/**
 * Запись (record) — неизменяемая сущность результата оценки ИМТ.
 * Свойства (имя, вес, рост, ИМТ, категория) не меняются после создания объекта,
 * что моделирует неизменяемую сущность, создаваемую один раз при проведении измерений.
 *
 * Запись не может наследоваться от другого класса (неявноextends java.lang.Record и является final),
 * но может реализовывать интерфейсы. Ниже реализован Comparable<BMIAssessment>,
 * что позволяет применять встроенную сортировку (List.sort, Collections.sort).
 */
public record BMIAssessment(String personName, double weight, double height, double bmi, BMICategory category)
        implements Comparable<BMIAssessment> {

    @Override
    public int compareTo(BMIAssessment other) {
        return Double.compare(this.bmi, other.bmi);
    }

    public String summary() {
        return String.format("%s | вес=%.2f, рост=%.2f | ИМТ=%.2f (%s)",
                personName, weight, height, bmi, category.getLabel());
    }
}
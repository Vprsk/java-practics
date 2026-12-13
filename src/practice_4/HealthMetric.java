package practice_4;
import java.util.Objects;

public class HealthMetric {
    private String name;
    private double value;

    public HealthMetric(String name, double value) {
        if (value <= 0) throw new IllegalArgumentException("Значение должно быть положительным");
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public double getValue() { return value; }

    public String getStatus() {
        return "Базовый показатель: " + name + " = " + value;
    }

    public String getInfo() {
        return name + ": " + value;
    }

    public String toString() {
        return "HealthMetric{" + name + "=" + value + "}";
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        HealthMetric h = (HealthMetric) o;
        return Double.compare(h.value, value) == 0 && Objects.equals(name, h.name);
    }

    public int hashCode() {
        return Objects.hash(name, value);
    }
}
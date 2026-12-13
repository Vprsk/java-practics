package practice_4;

public class HeartRate extends HealthMetric {
    private int age;

    public HeartRate(int bpm, int age) {
        super("Пульс", bpm);
        this.age = age;
    }

    @Override
    public String getStatus() {
        return getZone();
    }

    public String getZone() {
        int max = 220 - age;
        double v = getValue();
        return v < max * 0.5 ? "Покой" : v < max * 0.7 ? "Жиросжигание" : v < max * 0.85 ? "Кардио" : "Максимум";
    }

    public String getInfo() {
        return super.getInfo() + " — зона: " + getZone();
    }

    public String toString() {
        return "HeartRate{пульс=" + (int) getValue() + ", возраст=" + age + ", зона=" + getZone() + "}";
    }
}
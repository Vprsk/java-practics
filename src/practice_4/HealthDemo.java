package practice_4;

public class HealthDemo {
    public static void main(String[] args) {
        HealthMetric[] metrics = {
            new BMI(1.75, 70),
            new BMI(1.60, 50),
            new HeartRate(75, 30),
            new HeartRate(120, 25)
        };

        for (HealthMetric m : metrics) {
            System.out.println(m.getInfo());
            System.out.println("  Статус: " + m.getStatus());
            System.out.println("  " + m);
        }

        System.out.println("\n=== Демонстрация интерфейса HealthCalculatable (BMI.calculate) ===");
        HealthCalculatable calc = new BMI(1.75, 70);
        calc.calculate();

        HealthMetric a = new BMI(1.75, 70);
        HealthMetric b = new BMI(1.75, 70);
        System.out.println("\na.equals(b): " + a.equals(b));
        System.out.println("hashCode a: " + a.hashCode() + ", b: " + b.hashCode());
    }
}

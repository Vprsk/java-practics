package practice_5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class BMIDemo {

    public static void main(String[] args) {

        List<BMICalculator> calculators = new ArrayList<>();

        calculators.add(new MetricBMICalculator(70.0, 1.75));
        calculators.add(new MetricBMICalculator(50.0, 1.60));
        calculators.add(new MetricBMICalculator(90.0, 1.70));

        // 154 фунт ~ 70 кг, 69 дюймов ~ 1.75 м
        calculators.add(new ImperialBMICalculator(154.0, 69.0));
        calculators.add(new ImperialBMICalculator(110.0, 63.0));
        calculators.add(new ImperialBMICalculator(198.0, 67.0));

        System.out.println("До сортировки");
        printAll(calculators);

        Collections.sort(calculators);

        System.out.println("После сортировки");
        printAll(calculators);

    }

    private static void printAll(List<BMICalculator> list) {
        for (BMICalculator calc : list) {
            System.out.println(calc);
        }
    }
}
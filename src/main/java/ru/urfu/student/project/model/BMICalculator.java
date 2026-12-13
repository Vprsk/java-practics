package ru.urfu.student.project.model;

import java.util.Objects;

/**
 * Абстрактный базовый класс калькулятора индекса массы тела (BMI).
 * Определяет общий контракт для всех типов калькуляторов (метрическая и имперская системы),
 * хранит общие данные (вес и рост) и реализует интерфейс Comparable для сортировки
 * объектов по значению ИМТ стандартными средствами Java.
 */
public abstract class BMICalculator implements Comparable<BMICalculator> {

    protected double weight; // вес
    protected double height; // рост

    public BMICalculator(double weight, double height) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Вес должен быть положительным, получено: " + weight);
        }
        if (height <= 0) {
            throw new IllegalArgumentException("Рост должен быть положительным, получено: " + height);
        }
        this.weight = weight;
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public double getHeight() {
        return height;
    }

    public abstract double calculateBMI();

    public abstract String getCategory();

    public String getInfo() {
        return String.format("Вес: %.2f, Рост: %.2f, ИМТ: %.2f (%s)",
                weight, height, calculateBMI(), getCategory());
    }

    @Override
    public int compareTo(BMICalculator other) {
        return Double.compare(this.calculateBMI(), other.calculateBMI());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BMICalculator)) return false;
        BMICalculator that = (BMICalculator) o;
        return Double.compare(that.weight, weight) == 0
                && Double.compare(that.height, height) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(weight, height);
    }

    @Override
    public String toString() {
        return String.format("BMICalculator[ИМТ=%.2f, категория=%s]",
                calculateBMI(), getCategory());
    }
}
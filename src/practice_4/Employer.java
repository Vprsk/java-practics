package practice_4;
import java.util.Objects;

public class Employer {
    private String name;
    private double salary;
    private int hireYear;
    private String education;

    public Employer(String name, double salary, int hireYear, String education) {
        this.name = name;
        this.salary = salary;
        this.hireYear = hireYear;
        this.education = education;
    }

    public String getName() { return name; }
    public double getSalary() { return salary; }
    public int getHireYear() { return hireYear; }

    public String getInfo() {
        return name + ", зарплата: " + salary + ", образование: " + education;
    }

    public int calculateExperience() {
        return 2026 - hireYear;
    }

    public double calculateBonus() {
        return salary * 0.1;
    }

    public String toString() {
        return "Employer{" + name + ", стаж=" + calculateExperience() + " лет}";
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employer e = (Employer) o;
        return Double.compare(e.salary, salary) == 0 && hireYear == e.hireYear && Objects.equals(name, e.name);
    }

    public int hashCode() {
        return Objects.hash(name, salary, hireYear);
    }
}
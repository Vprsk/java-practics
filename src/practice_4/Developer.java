package practice_4;

public class Developer extends Employer {
    private String language;

    public Developer(String name, double salary, int hireYear, String education, String language) {
        super(name, salary, hireYear, education);
        this.language = language;
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.15;
    }

    @Override
    public String toString() {
        return "Developer{" + getName() + ", язык: " + language + ", бонус: " + calculateBonus() + "}";
    }
}
package practice_4;

public class Teacher extends Employer {
    private String subject;

    public Teacher(String name, double salary, int hireYear, String education, String subject) {
        super(name, salary, hireYear, education);
        this.subject = subject;
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.05;
    }

    @Override
    public String toString() {
        return "Teacher{" + getName() + ", предмет: " + subject + ", бонус: " + calculateBonus() + "}";
    }
}
package practice_4;

public class Manager extends Employer {
    private int teamSize;

    public Manager(String name, double salary, int hireYear, String education, int teamSize) {
        super(name, salary, hireYear, education);
        this.teamSize = teamSize;
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.2 + teamSize * 1000;
    }

    @Override
    public String toString() {
        return "Manager{" + getName() + ", команда: " + teamSize + ", бонус: " + calculateBonus() + "}";
    }
}
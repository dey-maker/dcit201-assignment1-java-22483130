// David Ackom Hayford | 22483130 | Question 3

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0); // Fixed stipend passed to super
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}

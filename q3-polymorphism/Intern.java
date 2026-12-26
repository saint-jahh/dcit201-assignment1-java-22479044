// Name: Dzah Kelvin Eli Kofi
// Student ID: 22479044
// DCIT 201 Assignment 1, Question 3

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() { return "Intern"; }
}

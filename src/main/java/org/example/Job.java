package org.example;

// Job beskriver ett arbete. Den visar vilka uppgifter som sparas för ett jobb.
public class Job {
    private String company;
    private double salary;

    // Konstruktor som initialiserar företag och lön.
    public Job(String company, double salary) {
        this.company = company;
        this.salary = salary;
    }

    // Getter för företag.
    public String getCompany() {
        return company;
    }

    // Setter för företag. Används för att ändra jobbets företag.
    public void setCompany(String company) {
        this.company = company;
    }

    public double getSalary() {
        return salary;
    }

    // Setter för lön. Används för att uppdatera lönesiffran.
    public void setSalary(double salary) {
        this.salary = salary;
    }
}

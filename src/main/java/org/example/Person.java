package org.example;

// KLass = en mall/beskrivning/ritning över hur objekten ser ut. Klassen skapar inget objekt
public class Person {
    private String name;
    private int birthYear;
    private Job job;

    //Konstruktör (som en funktion som används för att skapa objekt)
    public Person(String name, int birthYear) {
        this.name = name;
        this.birthYear = birthYear;
        // komposittion av objekt, en person HAR ett job
        this.job = null;
    }

    // går bra att ha flera olika konstruktörer
    public Person() {
        this.name = "";
        this.birthYear = 0;
        this.job = null;
    }

    //getter - kapslar in åtkomsten
    public Job getJob() {
        return job;
    }

    //getter - kapslar in förändringar
    public void setJob(Job job) {
        this.job = job;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }

    public void greet() {
        System.out.println("Hej jag heter " + this.name);
    }

    public String toString() {
        return "Name: " + this.name + " birtYear: " + this.birthYear;
    }
}

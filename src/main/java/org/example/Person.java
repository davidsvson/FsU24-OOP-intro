package org.example;

// Person är en klass som beskriver vilka egenskaper och beteenden en person har.
// Klassen är en mall, den i sig skapar inga objekt. Objekt skapas med new Person(...).
public class Person {
    // Fält/egenskaper lagras i objektet och är privata för att skydda datan.
    private String name;
    private int birthYear;
    private Job job;

    // Konstruktor som initialiserar namn och födelseår.
    // När vi skapar ett objekt med new Person("David", 1977) används denna konstruktor.
    public Person(String name, int birthYear) {
        this.name = name;
        this.birthYear = birthYear;
        // Jobbet sätts till null tills vi kopplar in ett Job-objekt senare.
        this.job = null;
    }

    // Standardkonstruktor utan parametrar.
    // Den skapar också ett Person-objekt, men med tomma standardvärden.
    public Person() {
        this.name = "";
        this.birthYear = 0;
        this.job = null;
    }

    // Getter för jobb. Genom att använda getter kan vi senare ändra implementationen utan att bryta andra delar av koden.
    public Job getJob() {
        return job;
    }

    // Setter för jobb. Här kan vi koppla ett Job-objekt till personen.
    public void setJob(Job job) {
        this.job = job;
    }

    // Getter för namn.
    public String getName() {
        return name;
    }

    // Setter för namn. Detta visar hur vi uppdaterar privata fält via metoder.
    public void setName(String name) {
        this.name = name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }

    // Ett beteende/metod för att låta personen hälsa.
    public void greet() {
        System.out.println("Hej jag heter " + this.name);
    }

    // toString() ger en läsbar textrepresentation av objektet.
    // Den används automatiskt när vi skriver ut objektet med System.out.println.
    public String toString() {
        return "Name: " + this.name + " birtYear: " + this.birthYear;
    }
}

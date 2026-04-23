package org.example;

public class Person {
    private String name;
    private int birthYear;
    private Job job;

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public Person(String name, int birthYear) {
        this.name = name;
        this.birthYear = birthYear;
        this.job = null;
    }

    public Person() {
        this.name = "";
        this.birthYear = 0;
        this.job = null;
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

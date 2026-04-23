package org.example;

public class Main {
    public static void main(String[] args) {

        // här skapas objekt utifrån klasserna. Endast är "new" används skapas ett nytt objekt
        Person p1 = new Person("David", 1977);
        Person p2 = new Person("Susan", 1984);

        // inget nytt objekt skapas, både p3 och p2 refererar till samma objekt
        Person p3 = p2;

        System.out.println(p1.getName());
        p1.setName("Laura");

        Person p10 = new Person();
        p3.setName("Lois");
        System.out.println(p2);

        Person p5 = p1;

        p1.greet();

        p2.greet();

        System.out.println(p1);


        Job job1 = new Job("intel", 1000.0);

        p1.setJob(job1);



    }
}
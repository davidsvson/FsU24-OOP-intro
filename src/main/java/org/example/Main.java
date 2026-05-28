package org.example;

public class Main {
    public static void main(String[] args) {
        // args är en array av kommandoradsargument. Vi använder den inte i detta exempel,
        // men den finns tillgänglig för att ta emot parametrar när programmet startas.

        // Skapar två nya Person-objekt med olika data.
        // Varje anrop till "new" skapar ett nytt objekt i minnet.
        Person p1 = new Person("David", 1977);
        Person p2 = new Person("Susan", 1984);

        // Här skapas inget nytt objekt. p3 pekar på samma Person-objekt som p2.
        // Det betyder att ändringar på p3 också påverkar p2.
        Person p3 = p2;

        // Läsning med getter. Vi hämtar namnet från p1 och skriver ut det.
        System.out.println(p1.getName());

        // Ändrar namnet för p1 med setName(). Detta påverkar endast p1 och alla referenser till samma objekt.
        p1.setName("Laura");

        // Skapar ett objekt med standardkonstruktören. Namn och födelseår får defaultvärden.
        Person p10 = new Person();

        // Eftersom p3 och p2 pekar på samma objekt, ändrar detta namnet för p2 också.
        p3.setName("Lois");

        // När vi skriver ut p2 används Person-klassens toString()-metod.
        System.out.println(p2);

        // Även p5 blir en referens till det samma objekt som p1.
        Person p5 = p1;

        // Anropar en metod som skriver en hälsning. Den använder objektets aktuella namn.
        p1.greet();
        p2.greet();

        // Skriv ut textrepresentationen av p1.
        System.out.println(p1);

        // Skapar ett Job-objekt och kopplar det till p1.
        // Detta visar komposition: en person kan ha ett jobb.
        Job job1 = new Job("intel", 1000.0);
        p1.setJob(job1);

        // Observera att vi inte skriver ut jobbinformation här,
        // men objektet är nu lagrat i p1.job.
    }
}

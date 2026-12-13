/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Clerk is a Person who works at the circus in an office/clerk job.
 * Due: [MM/DD/YYYY]
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Eugene Loh
 */

public class Clerk extends Person {
    private String job;

    public Clerk(String name, int age, int yearsWorked, String job) {
       //Student Code
       super(name, age, yearsWorked); // let Person store name, age, years worked
       this.job = job;
    }

    public String getJob() {
       //Student Code
       return job;
    }


    @Override
    public String toString() {
        return String.format(//Student Code
                "Name: %s\nAge: %d\nYears Worked: %d\nJob: %s",
                getName(), getAge(), getYearsWorked(), job);
    }

}

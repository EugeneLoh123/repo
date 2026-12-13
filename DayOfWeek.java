/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Enumeration of the days of the week, each with its ticket discount
 *              (10% on weekdays, no discount on weekends).
 * Due: [MM/DD/YYYY]
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Eugene Loh
 */

//Each day has a specific discount rate associated with it.
//Weekdays have 10% discount, weekends have no discount
public enum DayOfWeek {
    MONDAY(0.10),
    // Student Code
    TUESDAY(0.10),   // weekday - 10% discount
    WEDNESDAY(0.10), // weekday - 10% discount
    THURSDAY(0.10),  // weekday - 10% discount
    FRIDAY(0.10),    // weekday - 10% discount
    SATURDAY(0.0),   // weekend - no discount
    SUNDAY(0.0);

    private final double discount; // instance variable

    //Constructor for the DayOfWeek enum
    DayOfWeek(double discount) {
        this.discount = discount;
    }

    //Public method provides access to the discount value associated with a specific enum constant.
    public double getDiscount() {
        return discount;
    }
}

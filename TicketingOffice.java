/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: TicketingOffice is a circus building (where tickets are sold)
 *              that implements the Building interface.
 * Due: [MM/DD/YYYY]
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Eugene Loh
 */

public class TicketingOffice implements Building {
	//instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;

    //constructor
    public TicketingOffice(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
    }

    @Override
	//setSize()
        //Student Code
    public void setSize(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
	//getLength()
        //Student Code
    public double getLength() {
        return length;
    }

    @Override
	//getWidth()
        //Student Code
    public double getWidth() {
        return width;
    }

    @Override
	//setColor()
        //Student Code
    public void setColor(String color) {
        this.color = color;
    }

    @Override
	//getColor()
        //Student Code
    public String getColor() {
        return color;
    }

    @Override
	//setBuildingType()
        //Student Code
    public void setBuildingType(String type) {
        this.buildingType = type;
    }

    @Override
	//getBuildingType()
        //Student Code
    public String getBuildingType() {
        return buildingType;
    }

    @Override
	//toString()
        //Student Code
    public String toString() {
        return String.format("Building Type: %s\nColor: %s\nLength: %.2f\nWidth: %.2f",
                buildingType, color, length, width);
    }

}

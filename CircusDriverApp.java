/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Menu-driven driver for Bob's Circus. Lets the user add animals,
 *              persons, and buildings, generate tickets, display, sort, and
 *              search, and validates numeric input with CustomInputMismatchException.
 * Due: [MM/DD/YYYY]
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Eugene Loh
 */

import java.util.InputMismatchException;
import java.util.Scanner;

public class CircusDriverApp {
    public static void main(String[] args) {
        Circus circus = new Circus();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Bob's Circus Management System!");

        while (!exit) {
            try {
                // Display menu
                System.out.println("\nMenu:");
                System.out.println("1. Add Animal");
                System.out.println("2. Add Person");
                System.out.println("3. Add Building");
                System.out.println("4. Generate Ticket");
                System.out.println("5. Display All Animals");
                System.out.println("6. Display All Persons");
                System.out.println("7. Display All Buildings");
                System.out.println("8. Sort Animals by Age");
                System.out.println("9. Sort Animals by Name");
                System.out.println("10. Search Animal by Name");
                System.out.println("11. Exit\n");

                System.out.print("Choose an option: ");
              
                // Use validateInput method
                int choice = 0;
                boolean validInput = false;

                // Retry until valid input is received
                while (!validInput) {
                    try {
			  // Student Code
                        choice = validateInput(scanner);
                        validInput = true;
                    } catch (CustomInputMismatchException e) {
                        // Student Code to print error message 
                        System.out.println(e.getMessage());
                        System.out.print("Choose an option: ");
                    }
                }
   

                switch (choice) {
                    case 1:
                        handleAddAnimal(circus, scanner);
                        break;
                    case 2:
                        handleAddPerson(circus, scanner);
                        break;
                    case 3:
                        handleAddBuilding(circus, scanner);
                        break;
                    case 4:
                        handleGenerateTicket(scanner);
                        break;
                    case 5:
                        System.out.println("Displaying all animals:");
                        System.out.println("---------------------------");
                        circus.displayAllAnimals();
                        break;
                    case 6:
                        System.out.println("Displaying all persons:");
                        System.out.println("---------------------------");
                        circus.displayAllPersons();
                        break;
                    case 7:
                        System.out.println("Displaying all buildings:");
                        System.out.println("---------------------------");
                        circus.displayAllBuildings();
                        break;
                    case 8:
                        System.out.println("Sorting animals by age...");
                        circus.sortAnimalsByAge();
                        System.out.println("Animals sorted by age.");
                        break;
                    case 9:
                        System.out.println("Sorting animals by name...");
                        circus.sortAnimalsByName();
                        System.out.println("Animals sorted by name.");
                        break;                       
                    case 10:
                        System.out.print("Enter the name of the animal to search: ");
                        scanner.nextLine(); // Consume the leftover newline
                        String searchName = scanner.nextLine();
                        circus.searchAnimalByName(searchName);
                        break;
                    case 11:
                        exit = true;
                        System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
       
                } catch (Exception e) {
		            System.out.println("An unexpected error occurred: " + e.getMessage());
		            e.printStackTrace();
                } 
            
        }

        // print the programmer's name at the end of the output
        System.out.println("Programmer: Eugene Loh");
        scanner.close();
    }

    
    private static int validateInput(Scanner scanner) throws CustomInputMismatchException {
        try {
             // Student Code
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            // Student Code
            scanner.nextLine(); // throw away the bad input so the user can try again
            throw new CustomInputMismatchException(); // Student Code;
        }
    }

    // Keeps asking until the user types a whole number between min and max,
    // then clears the rest of the line.
    private static int readInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = validateInput(scanner);
                scanner.nextLine(); // consume the leftover newline
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number from " + min + " to " + max + ".");
            } catch (CustomInputMismatchException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Keeps asking until the user types a number greater than 0,
    // then clears the rest of the line.
    private static double readPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine(); // consume the leftover newline
                if (value > 0) {
                    return value;
                }
                System.out.println("Please enter a number greater than 0.");
            } catch (InputMismatchException e) {
                scanner.nextLine(); // throw away the bad input
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Keeps asking until the user types some text (not blank).
    private static String readText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("This field cannot be blank.");
        }
    }
    
    // handleAddAnimal()
    // Student Code
    private static void handleAddAnimal(Circus circus, Scanner scanner) {
        scanner.nextLine(); // consume the newline left over from the menu choice

        System.out.println("\nSelect animal type:");
        System.out.println("1. Dog");
        System.out.println("2. Horse");
        System.out.println("3. Bird");
        System.out.println("4. Lion");
        int type = readInt(scanner, "Enter your choice: ", 1, 4);

        String name = readText(scanner, "Enter name: ");
        int age = readInt(scanner, "Enter age: ", 0, 100);
        String species = readText(scanner, "Enter species: ");
        String color = readText(scanner, "Enter color: ");

        // polymorphism - every animal is stored as an Animal
        Animal animal;
        switch (type) {
            case 1:
                animal = new Dog(name, age, species, color);
                break;
            case 2:
                animal = new Horse(name, age, species, color);
                break;
            case 3:
                animal = new Bird(name, age, species, color);
                break;
            default:
                animal = new Lion(name, age, species, color);
                break;
        }

        circus.addAnimal(animal);
        System.out.println("Animal added successfully.");
        animal.move();
        animal.makeSound();
    }
	
    // handleAddPerson()
    // Student Code
    private static void handleAddPerson(Circus circus, Scanner scanner) {
        scanner.nextLine(); // consume the newline left over from the menu choice

        System.out.println("\nSelect person type:");
        System.out.println("1. Clerk");
        System.out.println("2. Acrobatic");
        int type = readInt(scanner, "Enter your choice: ", 1, 2);

        String name = readText(scanner, "Enter name: ");
        int age = readInt(scanner, "Enter age: ", 1, 120);
        int yearsWorked = readInt(scanner, "Enter years worked: ", 0, 100);
        String job = readText(scanner, "Enter job: ");

        Person person;
        if (type == 1) {
            person = new Clerk(name, age, yearsWorked, job);
        } else {
            person = new Acrobatic(name, age, yearsWorked, job);
        }

        circus.addPerson(person);
        System.out.println("Person added successfully.");
    }
	
    // handleAddBuilding()
    // Student Code
    private static void handleAddBuilding(Circus circus, Scanner scanner) {
        scanner.nextLine(); // consume the newline left over from the menu choice

        System.out.println("\nSelect building type:");
        System.out.println("1. Arena");
        System.out.println("2. Ticketing Office");
        int type = readInt(scanner, "Enter your choice: ", 1, 2);

        String color = readText(scanner, "Enter color: ");
        double length = readPositiveDouble(scanner, "Enter length: ");
        double width = readPositiveDouble(scanner, "Enter width: ");

        Building building;
        if (type == 1) {
            building = new Arena(color, length, width);
        } else {
            building = new TicketingOffice(color, length, width);
        }

        circus.addBuilding(building);
        System.out.println("Building added successfully.");
    }

    /**
     * Calculates the cost of one group of tickets. The day, customer, and seat
     * discounts are added together and taken off the price, and a T-level seat
     * doubles the price.
     * @param basePrice the regular price of one ticket
     * @param dayDiscount the day discount (0.10 = 10%)
     * @param customerDiscount the customer-type discount
     * @param seatMultiplier 2.0 for a T-level seat, otherwise 1.0
     * @param seatDiscount the seat discount (0.05 for upper level)
     * @param numberOfTickets how many tickets are in this group
     * @return the total cost of this group of tickets
     */
    public static double calculateBatchTotal(double basePrice, double dayDiscount,
            double customerDiscount, double seatMultiplier, double seatDiscount,
            int numberOfTickets) {
        double totalDiscount = dayDiscount + customerDiscount + seatDiscount;
        double pricePerTicket = basePrice * seatMultiplier * (1 - totalDiscount);
        return pricePerTicket * numberOfTickets;
    }



    private static void handleGenerateTicket(Scanner scanner) {
        double totalAmount = 0;
        double basePrice;
        StringBuilder ticketDetails = new StringBuilder();
        boolean addMoreTickets = true;

        System.out.print("\nEnter ticket base price: ");
        basePrice = scanner.nextDouble();
        scanner.nextLine();

        ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

        while (addMoreTickets) {
            // Select day of the week
            System.out.println("\nSelect day of the week:");
            for (int i = 0; i < DayOfWeek.values().length; i++) {
                DayOfWeek day = DayOfWeek.values()[i];
                if (day.getDiscount() > 0) {
                    System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
                } else {
                    System.out.printf("%d. %s%n", i + 1, day);
                }
            }
            System.out.print("\nEnter your choice: ");
            int dayChoice = scanner.nextInt();
            scanner.nextLine();

            if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
                System.out.println("Invalid choice. Please select a valid day.");
                continue;
            }

            DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
            double dayDiscount = selectedDay.getDiscount();

            // Select customer type
            System.out.println("\nEnter customer type:");
            System.out.println("1. Child (10% discount)");
            System.out.println("2. Student (10% discount)");
            System.out.println("3. Adult");
            System.out.println("4. Senior (5% discount)");
            System.out.print("\nEnter your choice: ");
            int customerType = scanner.nextInt();
            scanner.nextLine();

            double customerDiscount = 0.0;
            String customerTypeName = "";
            switch (customerType) {
                case 1:
                    customerDiscount = 0.10;
                    customerTypeName = "child";
                    break;
                case 2:
                    customerDiscount = 0.10;
                    customerTypeName = "student";
                    break;
                case 3:
                    customerTypeName = "adult";
                    break;
                case 4:
                    customerDiscount = 0.05;
                    customerTypeName = "senior";
                    break;
                default:
                    System.out.println("Invalid customer type. Please try again.");
                    continue;
            }

            // Select seat location
            System.out.println("\nSeat Location in the Arena:");
            System.out.println("1. Lower level");
            System.out.println("2. T-level (double ticket price)");
            System.out.println("3. Upper level (5% discount)");
            System.out.print("\nEnter your choice: ");
            int seatLocation = scanner.nextInt();
            scanner.nextLine();

            // reject a seat choice that is not 1, 2, or 3
            if (seatLocation < 1 || seatLocation > 3) {
                System.out.println("Invalid seat location. Please try again.");
                continue;
            }

            double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
            double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;

            System.out.print("Enter number of tickets: ");
            int numberOfTickets = scanner.nextInt();
            scanner.nextLine();

            // must buy at least one ticket
            if (numberOfTickets < 1) {
                System.out.println("Number of tickets must be at least 1. Please try again.");
                continue;
            }

            // Calculate discounts and total price for this batch of tickets
            // Student Code
            double batchTotal = calculateBatchTotal(basePrice, dayDiscount, customerDiscount,
                    seatMultiplier, seatDiscount, numberOfTickets);
            String seatName = (seatLocation == 1) ? "Lower level"
                    : (seatLocation == 2) ? "T-level" : "Upper level";

            // Add to total amount
            // Student Code
            totalAmount += batchTotal;

            // Append details of this batch to the ticket details
            // Student Code
            ticketDetails.append(String.format("%d %s ticket(s) for %s, %s seat: $%.2f%n",
                    numberOfTickets, customerTypeName, selectedDay, seatName, batchTotal));

            // Append details of this batch to the ticket details
            // Student Code           
            ticketDetails.append(String.format(
                    "   Discounts - Day: %.0f%%, Customer: %.0f%%, Seat: %.0f%%%s%n%n",
                    dayDiscount * 100, customerDiscount * 100, seatDiscount * 100,
                    (seatMultiplier > 1) ? " (T-level: price doubled)" : ""));

            // Ask user to add more tickets
            System.out.print("\nDo you want to add more tickets? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            addMoreTickets = response.equals("y");
        }

        // Display ticket calculation details
        System.out.println("\nTicket Calculation Details:");
        System.out.println("---------------------------");
        System.out.println(ticketDetails);

        // Display final total amount
        System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
        System.out.println("Enjoy the show!");
    }


   
}

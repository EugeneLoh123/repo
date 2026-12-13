/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Student JUnit 5 tests for the Circus class.
 * Due: [MM/DD/YYYY]
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Eugene Loh
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CircusTestStudent {

    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    // helper - runs the code and returns everything it printed
    private String captureOutput(Runnable code) {
        java.io.PrintStream originalOut = System.out;
        java.io.ByteArrayOutputStream buffer = new java.io.ByteArrayOutputStream();
        try {
            System.setOut(new java.io.PrintStream(buffer));
            code.run();
        } finally {
            System.setOut(originalOut);
        }
        return buffer.toString();
    }

    @Test
    void testConstructorStartsEmpty() {
        assertTrue(circus.getAnimals().isEmpty());
        assertTrue(circus.getPersons().isEmpty());
        assertTrue(circus.getBuildings().isEmpty());
    }

    @Test
    void testAddAnimalsOfEveryType() {
        circus.addAnimal(new Dog("Rex", 4, "Beagle", "White"));
        circus.addAnimal(new Horse("Thunder", 7, "Arabian", "Black"));
        circus.addAnimal(new Bird("Polly", 3, "Parrot", "Green"));
        circus.addAnimal(new Lion("Nala", 5, "Panthera leo", "Tan"));
        circus.addAnimal(null); // ignored
        assertEquals(4, circus.getAnimals().size());
    }

    @Test
    void testAddPersonsAndBuildings() {
        circus.addPerson(new Clerk("Ann", 40, 10, "Cashier"));
        circus.addPerson(new Acrobatic("Ben", 25, 3, "Juggler"));
        circus.addBuilding(new Arena("Red", 100, 50));
        circus.addBuilding(new TicketingOffice("Blue", 20, 10));
        circus.addPerson(null);   // ignored
        circus.addBuilding(null); // ignored
        assertEquals(2, circus.getPersons().size());
        assertEquals(2, circus.getBuildings().size());
    }

    @Test
    void testDisplayAll() {
        circus.addAnimal(new Dog("Rex", 4, "Beagle", "White"));
        circus.addPerson(new Clerk("Ann", 40, 10, "Cashier"));
        circus.addBuilding(new Arena("Red", 100, 50));
        assertTrue(captureOutput(() -> circus.displayAllAnimals()).contains("Name: Rex"));
        assertTrue(captureOutput(() -> circus.displayAllPersons()).contains("Name: Ann"));
        assertTrue(captureOutput(() -> circus.displayAllBuildings()).contains("Building Type: Arena"));
    }

    @Test
    void testDisplayWhenEmpty() {
        assertTrue(captureOutput(() -> circus.displayAllAnimals()).contains("No animals"));
        assertTrue(captureOutput(() -> circus.displayAllPersons()).contains("No persons"));
        assertTrue(captureOutput(() -> circus.displayAllBuildings()).contains("No buildings"));
    }

    @Test
    void testSortByAge() {
        circus.addAnimal(new Horse("Thunder", 7, "Arabian", "Black"));
        circus.addAnimal(new Bird("Polly", 3, "Parrot", "Green"));
        circus.addAnimal(new Lion("Nala", 5, "Panthera leo", "Tan"));
        circus.addAnimal(new Dog("Rex", 1, "Beagle", "White"));
        circus.sortAnimalsByAge();
        List<Animal> animals = circus.getAnimals();
        assertEquals("Rex", animals.get(0).getName());
        assertEquals("Polly", animals.get(1).getName());
        assertEquals("Nala", animals.get(2).getName());
        assertEquals("Thunder", animals.get(3).getName());
    }

    @Test
    void testSortByNameIgnoresCase() {
        circus.addAnimal(new Horse("thunder", 7, "Arabian", "Black"));
        circus.addAnimal(new Bird("Polly", 3, "Parrot", "Green"));
        circus.addAnimal(new Lion("nala", 5, "Panthera leo", "Tan"));
        circus.addAnimal(new Dog("Ace", 1, "Beagle", "White"));
        circus.sortAnimalsByName();
        List<Animal> animals = circus.getAnimals();
        assertEquals("Ace", animals.get(0).getName());
        assertEquals("nala", animals.get(1).getName());
        assertEquals("Polly", animals.get(2).getName());
        assertEquals("thunder", animals.get(3).getName());
    }

    @Test
    void testSortEmptyAndSingleList() {
        // boundary cases - nothing should break
        circus.sortAnimalsByAge();
        circus.sortAnimalsByName();
        assertEquals(0, circus.getAnimals().size());
        circus.addAnimal(new Dog("Rex", 4, "Beagle", "White"));
        circus.sortAnimalsByAge();
        circus.sortAnimalsByName();
        assertEquals("Rex", circus.getAnimals().get(0).getName());
    }

    @Test
    void testSearchFoundAndNotFound() {
        Lion nala = new Lion("Nala", 5, "Panthera leo", "Tan");
        circus.addAnimal(new Dog("Rex", 4, "Beagle", "White"));
        circus.addAnimal(nala);
        String found = captureOutput(() -> assertSame(nala, circus.searchAnimalByName("nala")));
        assertTrue(found.contains("Animal found"));
        String notFound = captureOutput(() -> assertNull(circus.searchAnimalByName("Dumbo")));
        assertTrue(notFound.contains("Animal not found"));
    }

    @Test
    void testSearchEmptyCircus() {
        captureOutput(() -> assertNull(circus.searchAnimalByName("Rex")));
    }
}

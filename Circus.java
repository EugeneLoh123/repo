/*
 * Class: CMSC 203
 * Instructor: Gary Thai
 * Description: Circus is the data manager. It keeps ArrayLists of animals,
 *              persons, and buildings, displays them, sorts the animals with
 *              selection sort (by age or name), and searches animals by name.
 * Due: [MM/DD/YYYY]
 * Platform/Compiler: Eclipse IDE / Java JDK
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Eugene Loh
 */

import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;


    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();

    }

    // Add building
    // Student Code
    /**
     * Adds a building to the circus.
     * @param building the building to add (null is ignored)
     */
    public void addBuilding(Building building) {
        if (building != null) {
            buildings.add(building);
        }
    }


    // Display building
    // Student Code
    /**
     * Prints every building using its toString() method.
     */
    public void displayAllBuildings() {
        if (buildings.isEmpty()) {
            System.out.println("No buildings to display.");
            return;
        }
        for (Building building : buildings) {
            System.out.println(building);
            System.out.println();
        }
    }


    // Add person
    // Student Code
    /**
     * Adds a person (Clerk or Acrobatic) to the circus.
     * @param person the person to add (null is ignored)
     */
    public void addPerson(Person person) {
        if (person != null) {
            persons.add(person);
        }
    }


    // Display person
    // Student Code
    /**
     * Prints every person using its toString() method.
     */
    public void displayAllPersons() {
        if (persons.isEmpty()) {
            System.out.println("No persons to display.");
            return;
        }
        for (Person person : persons) {
            System.out.println(person);
            System.out.println();
        }
    }


    // Add animal
    // Student Code
    /**
     * Adds an animal to the circus.
     * @param animal the animal to add (null is ignored)
     */
    public void addAnimal(Animal animal) {
        if (animal != null) {
            animals.add(animal);
        }
    }


    // Display animal using toString() method
    // Student Code
    /**
     * Prints every animal using its toString() method.
     */
    public void displayAllAnimals() {
        if (animals.isEmpty()) {
            System.out.println("No animals to display.");
            return;
        }
        for (Animal animal : animals) {
            System.out.println(animal);
            System.out.println();
        }
    }


    // Selection sort to sort animals by age
    // Student Code
    /**
     * Sorts the animals from youngest to oldest using selection sort.
     */
    public void sortAnimalsByAge() {
        for (int i = 0; i < animals.size() - 1; i++) {
            // find the youngest animal in the unsorted part of the list
            int minIndex = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getAge() < animals.get(minIndex).getAge()) {
                    minIndex = j;
                }
            }
            swap(i, minIndex);
        }
    }


    // Selection sort to sort animals by name
    // Student Code
    /**
     * Sorts the animals alphabetically by name (ignoring case) using selection sort.
     */
    public void sortAnimalsByName() {
        for (int i = 0; i < animals.size() - 1; i++) {
            // find the name that comes first alphabetically in the unsorted part
            int minIndex = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getName().compareToIgnoreCase(animals.get(minIndex).getName()) < 0) {
                    minIndex = j;
                }
            }
            swap(i, minIndex);
        }
    }

    // helper for the selection sorts - swaps two animals in the list
    private void swap(int first, int second) {
        if (first != second) {
            Animal temp = animals.get(first);
            animals.set(first, animals.get(second));
            animals.set(second, temp);
        }
    }


    // Search for an animal by name
    // Student Code
    /**
     * Searches the animals for a name (sequential search, ignoring case) and
     * prints the result.
     * @param name the name to look for
     * @return the first animal with that name, or null if none is found
     */
    public Animal searchAnimalByName(String name) {
        if (name != null) {
            for (Animal animal : animals) {
                if (animal.getName().equalsIgnoreCase(name.trim())) {
                    System.out.println("Animal found:");
                    System.out.println(animal);
                    return animal;
                }
            }
        }
        System.out.println("Animal not found: " + name);
        return null;
    }

    /**
     * Gets the list of animals.
     * @return the animals list
     */
    public List<Animal> getAnimals() {
        return animals;
    }

    /**
     * Gets the list of persons.
     * @return the persons list
     */
    public List<Person> getPersons() {
        return persons;
    }

    /**
     * Gets the list of buildings.
     * @return the buildings list
     */
    public List<Building> getBuildings() {
        return buildings;
    }


}

import java.util.ArrayList;

public class Cage {

    // ===== Instance Variables =====
    private ArrayList<Animal> animals;

    // ===== Constructors =====

    /**
     * No-arg constructor:
     * REQUIRED: create animals list
     * REQUIRED: add at least 1 random Animal
     */
    public Cage() {
        // instantiate animals
        animals = new ArrayList<Animal>();
        // add at least one new Animal() to the list
        animals.add(new Animal());
    }

    /**
     * Parameterized constructor:
     * REQUIRED: create animals list
     * REQUIRED: add the provided animal to the list
     */
    public Cage(Animal animal) {
        // instantiate animals
        animals = new ArrayList<Animal>();
        // add provided animal
        animals.add(animal);
    }

    // ===== Getters / Setters (careful!) =====
    public int getNumAnimals() {
        // return the number of animals in the cage
        return animals.size();
    }

    public Animal getAnimalAtIndex(int index) {
        // return the animal at index (or null if invalid)
        if (index >= 0 && index < animals.size()) return animals.get(index);
        return null;
    }
     
    // ===== Behaviors =====

    /**
     * REQUIRED: add an animal;
     */
    public void addAnimal(Animal animal) {
      animals.add(animal);
    }

    /**
     * REQUIRED: remove an animal if it exists; return true if removed.
     */
    public boolean removeAnimal(Animal animal) {
      if (animals.contains(animal)) {
         animals.remove(animal);
         return true;
      }
      return false;
    }

    @Override
    public String toString() {
        // return a friendly description including all animals
        // Example: "Cage with 3 animals: [Animal{...}, Animal{...}]"
        return "(Cage with " + getNumAnimals() + " animals " + animals + ")";
    }
    
    public static void main(String args[]) {
      Cage c = new Cage();
      c.addAnimal(new Animal());
      System.out.println(c);
      System.out.println(c.getNumAnimals());
      System.out.println(c.getAnimalAtIndex(1));
      Animal l = new Animal("Lion");
      c = new Cage(l);
      System.out.println(c);
      c.addAnimal(new Animal());
      System.out.println(c);
      System.out.println(c.removeAnimal(l));
      System.out.println(c);
      System.out.println(c.getAnimalAtIndex(-1));
      System.out.println(c.getAnimalAtIndex(1));
    }
}

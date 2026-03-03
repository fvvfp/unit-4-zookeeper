import java.util.ArrayList;

public class Zoo {

    // ===== Instance Variables =====
    // Create (but do not instantiate) a private instance variable called "cages".
    // This variable is an ArrayList of Cages.
    private ArrayList<Cage> cages;

    // ===== Constructors =====

    /**
     * No-arg constructor:
     * REQUIRED: instantiate cages list
     * REQUIRED: create 3 cages, each with starting animal(s)
     */
    public Zoo() {
        // instantiate cages
        cages = new ArrayList<Cage>();
        // TODO: add 3 new Cage() objects to cages
        for (int i = 0; i < 3; i++) cages.add(new Cage());
    }

    /**
     * Overloaded constructor example:
     * REQUIRED: demonstrate constructor overloading.
     * Creates a Zoo with numCages cages.
     */
    public Zoo(int numCages) {
        // instantiate cages
        cages = new ArrayList<Cage>();
        // TODO: add numCages cages (each should start with at least one animal)
        for (int i = 0; i < numCages; i++) cages.add(new Cage());
    }

    // ===== Methods =====

    /**
     * REQUIRED: return total Animal objects ever created.
     * Must use Animal's static counter.
     */
    public int howManyAnimals() {
        // return Animal.getAnimalCount()
        return Animal.getAnimalCount();
    }

    /**
     * REQUIRED:
     * Add the animal to the cage ONLY IF the cage belongs to this zoo.
     * Return true if successful, false otherwise.
     */
    public boolean putAnimalInCage(Cage cage, Animal animal) {
        // 
        // 1) check whether 'cage' is in 'cages'
        // 2) if yes, add animal to that cage and return true
        // 3) otherwise return false
        if (cages.contains(cage)) {
            cage.addAnimal(animal);
            return true;
        }
        return false;
    }

    /**
     * REQUIRED: move an animal between cages
     * only if BOTH cages belong to this Zoo.
     */
    public boolean moveAnimal(Cage from, Cage to, Animal animal) {
        // 
        // - verify from and to are in this Zoo
        // - verify animal is in from
        // - remove from 'from' and add to 'to'
        if (cages.contains(from) && cages.contains(to) && from.removeAnimal(animal)) {
            to.addAnimal(animal);
            return true;    
        }
        return false;
    }

    // ===== Getters =====

    public ArrayList<Cage> getCages() {
        return cages;
    }

    public Cage getCageAtIndex(int index) {
        // TODO: return cage at index (or null if invalid)
        if (index >= 0 && index < cages.size()) return cages.get(index);
        return null;
    }

    public String toString() {
        // TODO: return a readable multi-line summary of the zoo and its cages
        // (How many cages, and each cage's contents.)
        String returning =  "(Zoo with " + cages.size() + " cages:";
        for (int i = 0; i < cages.size(); i++) {
            returning += "\n  " + cages.get(i);
        }
        return returning + ")";
    }

    // ===== Main for Testing (not graded) =====
    public static void main(String[] args) {

        // Create a zoo with default constructor
        Zoo z = new Zoo();
        System.out.println(z);
        
        // Demonstrate howManyAnimals
        System.out.println(z.howManyAnimals());
        
        // Try adding a new animal into cage 0
        Animal a = new Animal();
        z.putAnimalInCage(z.getCageAtIndex(0), a);
        System.out.println(z);
        
        // Move an animal from one cage to another
        z.moveAnimal(z.getCageAtIndex(0), z.getCageAtIndex(1), a);
        System.out.println(z);
        
        // Move an animal from one cage to a cage that doesn't exist in this Zoo and see what gets
        // returned from moveAnimal
        System.out.println(z.moveAnimal(z.getCageAtIndex(1), new Cage(), a));
        
        // Try adding to a cage that does NOT belong to this zoo
        System.out.println(z.putAnimalInCage(new Cage(), new Animal()));
        
        
        System.out.println(z.moveAnimal(z.getCageAtIndex(1), z.getCageAtIndex(2), new Animal()));
        
        // Speak demo
        for (Cage c : z.getCages()) {
            for (int i = 0; i < c.getNumAnimals(); i++) {
               System.out.println(c.getAnimalAtIndex(i).speak());
            }
        }
        
    }
}

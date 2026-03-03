public class Animal {

    // ===== Instance Variables =====
    private String animalType;

    // ===== Static Variables =====
    private static int animalCount = 0;

    // Optional: a fixed menu of animal types to choose from
    private static final String[] TYPES = {
        "Dolphin", "Donkey", "Frog", "Hyena", "Lion", "Snake", "Dove", "Goat"
    };

    // ===== Constructors =====

    /**
     * No-arg constructor:
     * REQUIRED: choose a random animal type
     * REQUIRED: increment animalCount
     */
    public Animal() {
        // set animalType to a random type from TYPES
        animalType = randomAnimalType();
        // increment animalCount
        animalCount++;
    }

    /**
     * Parameterized constructor:
     * REQUIRED: set animalType to type
     * REQUIRED: increment animalCount
     */
    public Animal(String type) {
        // set animalType
        animalType = type;
        // increment animalCount
        animalCount++;
    }

    // ===== Getters / Setters =====

    public String getAnimalType() {
        return animalType;
    }
    
    public void setAnimalType(String animalType) {
      this.animalType = animalType;
    }

    // ===== Class-level getter =====
    public static int getAnimalCount() {
        return animalCount;
    }

    // ===== Behaviors =====

    /**
     * REQUIRED: returns a sound based on animalType.
     * You may choose your own sounds; keep it consistent.
     */
    public String speak() {
        // return a sound depending on animalType
        // Example idea:
        // if (animalType.equals("Lion")) return "Roar!";
        switch(animalType) {
         case "Dolphin":
            return "clickclickWHEEEEE";
         case "Donkey":
            return "heehaw";
         case "Frog":
            return "ribbitCROAKribbit";
         case "Hyena":
            return "hEehEehee";
         case "Lion":
            return "ROAR";
         case "Snake":
            return "hissss";
         case "Dove":
            return "who cooks for you";
         case "Goat":
            return "GaAAAAaaaAaAAAAaAA";
      }
      return "[silence]";
    }

    /**
     * OPTIONAL helper: return a random animal type from TYPES.
     */
    private static String randomAnimalType() {
      return TYPES[(int)(Math.random()*TYPES.length)];
    }

    public String toString() {
        return "(Animal type: " + animalType + ", Speech: " + speak() + ")";
    }
    
    public static void main(String[] args) {
      Animal a = new Animal("Dolphin");
      System.out.println(a);
      System.out.println(a.getAnimalType());
      System.out.println(a.speak());
      a.setAnimalType("Frog");
      System.out.println(a);
      System.out.println(a.getAnimalType());
      System.out.println(a.speak());
      
      for (int i = 0; i < 3; i++) {
         System.out.println();
         a = new Animal();
         System.out.println(a.speak());
      }
      
      System.out.println("\n" + Animal.getAnimalCount());
    }
}

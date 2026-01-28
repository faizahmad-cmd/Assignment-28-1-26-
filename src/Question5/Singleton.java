package Question5;

public class Singleton {
    private static Singleton instance;

    // Private constructor
    private Singleton() {
        System.out.println("Singleton instance created");
    }

    //  Public static method to get the instance
    public static Singleton getInstance() {

        // Create object only when instance is null
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
    public void showMessage() {
        System.out.println("Hello from Singleton");
    }
}

package Question2;

public class User {

    private String firstName;
    private String lastName;
    private int age;
    private String phoneNumber;

    public User(String firstName, String lastName, int age, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.phoneNumber = phoneNumber;
    }

    public String toFileString() {
        return firstName + "," + lastName + "," + age + "," + phoneNumber;
    }
}

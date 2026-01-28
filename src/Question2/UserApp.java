package Question2;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class UserApp {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            try (FileWriter writer = new FileWriter("users.txt", true)) {

                while (true) {

                    System.out.print("Enter First Name: ");
                    String firstName = sc.nextLine();

                    System.out.print("Enter Last Name: ");
                    String lastName = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Phone Number: ");
                    String phoneNumber = sc.nextLine();

                    // Create User
                    User user = new User(firstName, lastName, age, phoneNumber);

                    // Write to file
                    writer.write(user.toFileString() + System.lineSeparator());
                    writer.flush();

                    System.out.println("User saved successfully!");

                    // Ask to continue
                    System.out.println("Do you want to create a new user sir!!!? (Type QUIT to exit)");
                    String choice = sc.nextLine();

                    if ("quit".equalsIgnoreCase(choice)) {
                        System.out.println("Alright sir , !!! ");
                        break;
                    }
                }

            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            }

            sc.close();
        }


}

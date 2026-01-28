package Question3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class WordCount {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter file path:");
        String filePath = sc.next();

        System.out.println("Enter word to search:");
        String word = sc.next();

        int wordCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] words = line.split(" ");

                for (String w : words) {
                    if (w.equalsIgnoreCase(word)) {
                        wordCount++;
                    }
                }
            }

            System.out.println("Frequency of " + word + " is " + wordCount);

        } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally {
            sc.close();
        }
    }
}

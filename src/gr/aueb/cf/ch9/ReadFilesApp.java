package gr.aueb.cf.ch9;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Διαβάζει και επεξεργάζεται τα περιεχόμενα ενός αρχείου κειμένου.
 */
public class ReadFilesApp {

    public static void main(String[] args) {
        try {
            Path path = Path.of("C:\\Users\\eleft\\OneDrive\\Υπολογιστής\\HelloWorld.txt");

            for (String line : Files.readAllLines(path, StandardCharsets.UTF_8).toArray(new String[0])) {
                String[] tokens = line.split(" +");
                String lastname = tokens[0];
                String firstname = tokens[1];
                System.out.printf("Lastname: %s, Firstname: %s\n", lastname, firstname);
                for (int i = 2; i < tokens.length; i++) {
                    System.out.printf("%s ", tokens[i]);
                }

                System.out.println();
            }

        } catch (IOException e) {
            System.err.println("An error occured while reading the file: " + e.getMessage());
        }
    }
}

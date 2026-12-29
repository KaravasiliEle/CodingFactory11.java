package gr.aueb.cf.ch2;


import java.util.Scanner;

/**
 * Ο χρήστης εισάγει δύο ακεραίους απ΄το το stain (keyboard)
 * και υπολογίζει το άθροισμα και το εκτυπώνει.
 */
public class AddScannerApp {

    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση των μεταβλητών
        Scanner scanner = new Scanner(System.in); //stdin
        int num1 = 0;
        int num2 = 0;
        int sum = 0;

        // Input
        System.out.println("Εισάγετε δύο ακεραίους");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        // Process - Επεξεργασία Δεδομένων
        sum = num1 + num2;

        // Εκτύπωση αποτελέσματος

        System.out.printf("Το άθροισμα %d kai %d είναι %d", num1, num2, sum);

    }
}

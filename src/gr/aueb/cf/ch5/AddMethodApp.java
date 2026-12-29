package gr.aueb.cf.ch5;

/**
 * Υπολογίζει το άθροισμα δύο ακεραίων με τη
 * χρήση μεθόδου.
 */

public class AddMethodApp {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int sum = a + b;

        sum = add(a, b);

        System.out.println("Το άθροισμα είναι: " + sum);

    }
    public static int add(int a, int b) {
        return a + b;

        /*// Δήλωση και αρχικοποίηση μεταβλητών
        int sum = 0;

        //Process
        sum = a + b;

        // Επιστροφή του αποτελέσματος
        return sum;*/

    }
}

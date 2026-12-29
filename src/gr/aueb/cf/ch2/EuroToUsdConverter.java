package gr.aueb.cf.ch2;


import java.util.Scanner;

/**
 * Ο χρήστης δίνει ένα ακέραιο ποσό σε ευρώ και
 * το πρόγραμμα το μετατρέπει σε δολάρια ΗΠΑ
 * με βάση μία ισοτιμία. Έστω 1 ευρώ = 99 USA cents.
 *
 * Για παράδειγμα, αν ο χρήστης δώσει 100 ευρώ, τότε
 * τα συνολικά USA cents είναι 9900 και αυτό αντιστοιχεί
 * σε 99 USA Dollars και 0 USA cents.
 */
public class EuroToUsdConverter {

    public static void main(String[] args) {
        //Δήλωση και αρχικοποίηση μεταβλήτων
        Scanner in = new Scanner(System.in);
        int inputEuros = 0;
        int totalUsaCents = 0;
        int usaDollars = 0;
        int usdCents = 0;
        final int PARITY = 99;
        final int CENTS_PER_DOLLAR = 100;

        //Data Input
        System.out.println("Δώσε ευρώ");
        inputEuros = in.nextInt();

        //Process
        totalUsaCents = inputEuros * PARITY;
        usaDollars = totalUsaCents / 100;
        usdCents = totalUsaCents % 100;

        System.out.printf("%d ευρώ = %d δολάρια και %d cents", inputEuros, usaDollars, usdCents);



    }
}

package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Η {@Link BankApp} παρέχει μόνο μία υπηρεσία,
 * την υπηρεσία κατάθεσης
 */
public class BankApp {
    static double balance = 0.0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double ammount = 0.0;

        try {
            System.out.println("Εισάγετε το ποσό κατάθεσης: ");
            ammount = sc.nextInt();

            deposit(ammount);

            System.out.println("Η κατάθεση ήταν επιτυχής. Το νέο υπόλοιπο είναι: " + balance);
        } catch (Exception e) {
            System.out.println("Η κατάθεση απέτυχε.");
        }

    }

    /**
     * Καταθέτει ένα ποσό στο υπόλοιπο του λογαριασμού.
     * @param ammount Το ποσό που θα κατατεθεί. Πρέπει να είναι θετικός αριθμός.
     * @throws Exception Αν το ποσό είναι αρνητικός, δημιουργείται μία εξαίρεση.
     */
    public static void deposit(double ammount) throws Exception {   // checked exceptions
       try {
           if (ammount < 0) throw new Exception("Το πόσο δε μπορει να είναι αρνητικό");
           balance += ammount;
       }  catch (Exception e) {
           System.err.println("Σφάλμα: " + e.getMessage()); // logging
           throw e;                                         // rethrow
       }
    }
}


package gr.aueb.cf.ch4;

import java.util.Scanner;

/**
 * Demo ενός bank ΑΤΜ. Εμφανίζουμε ένα μενού επιλογών
 * για να ανάληψη και κατάθεση και το πρόγραμμα
 * υλοποιεί την επιλογή και δίνει και feedback στο χρήστη
 */
public class AtmApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 0;
        int choice = 0;
        int ammount = 0;

        while (true) {
            System.out.println("\n---- ATM Menu ----");
            System.out.println("1. Ανάληψη");
            System.out.println("2. Κατάθεση");
            System.out.println("3. Έξοδος");
            System.out.println("Επιλογή:");

            choice = sc.nextInt();

            if (choice == 3) {
                System.out.println("Έξοδος...");
                break;
            }

            switch (choice) {
                case 1:
                    System.out.println("Εισάγετε ποσό ανάληψης");
                    ammount = sc.nextInt();

                    if (ammount <= 0) {
                        System.out.println("Το ποσό πρέπει να είναι θετικό");
                        continue;
                    }
                    if (ammount > balance) {
                        System.out.println("Ανεπαρκές υπόλοιπο");
                        continue;
                    }

                    balance -= ammount; // balance = balance - ammount;
                    System.out.println("Νέο υπόλοιπό" + balance);
                    break;
                case 2:
                    System.out.println("Εισάγετε ποσό κατάθεσης");
                    ammount = sc.nextInt();

                    if (ammount <= 0) {
                        System.out.println("Το ποσό πρέπει να είναι θετικό");
                        continue;
                    }

                    balance += ammount;
                    System.out.println("Νέο υπόλοιπο" + balance);
                    break;
                default:
                    System.out.println("Λάθος επιλογή");
                    break;

            }

        }
    }
}

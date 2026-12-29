package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει το άθροισμα των βαθμών σε
 * κάποια μαθήματα, καθώς και το πλήθος των μαθημάτων
 * και το πρόγραμμα υπολογίζει τον μέσο όρο και στη
 * συνέχει, με βάση τον μέσο όρο, δίνει στον χρήστη
 * το ακόλουθο feedback: 9-10 Άριστα, 7-8 Πολύ Καλά,
 * 5-6 Καλά, <5 Αποτυχία. Υποθέτουμε ότι οι βαθμοί
 * είναι στην κλίμακα 0-10
 *
 * Data Rules
 *  Το άθροισμα των βαθμών δε μπορεί να είναι <0
 *  Το πλήθος δε μπορεί να είναι <=0
 *
 *  Αν το άθροισμα των βαθμών = -1, τότε Έξοδος
 *
 *Rule (ivariant)
 *  Ο μέσος όρος πρέπει να είναι 0 - 10
 */

public class GradesApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int totalMarks = 0;
        int moduleCount = 0;
        int average = 0;

        while (true) {
            System.out.println("Εισάγετε άθροισμα των βαθμών");
            totalMarks = sc.nextInt();

            if (totalMarks == 0) {
                System.out.println("Επιλέξατε έξοδο...");
                break;
            }

            if (totalMarks < -1) {
                System.out.println("Το άθροισμα πρέπει να είναι θετικός");
                continue;
            }

            System.out.println("Εισάγετε το πλήθος των μαθημάτων");
            moduleCount = sc.nextInt();

            if (moduleCount <= 0) {
                System.out.println("Το πλήθος των μαθημάτων πρέπει να είναι θετικός");
                continue;
            }

            average = totalMarks / moduleCount;

            if (average > 10) {     // || average < 0
                System.out.println("Ο μέσος όρος πρέπει να είναι >=0 και <=10");
                continue;
            }

            if (average >= 9) {
                System.out.println("Άριστα");
            } else if (average >= 7) {
                System.out.println("Πολύ καλά");
            } else if (average >= 5) {
                System.out.println("Καλά");
            } else {
                System.out.println("Αποτυχία");
            }
        }

    }
}

package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο. Το πρόγραμμα υπολογίζει
 * το απόλυτο του ακεραίου. Το απόλυτο ενός ακεραίου, είναι
 * πάντα θετικός.
 *
 * Για παράδειγμα, το απόλυτο του -5 είναι 5, ενώ
 * το απόλυτο του 5 είναι 5.
 */
public class AbsApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        int abs = 0;

        System.out.println("Εισάγετε έναν ακέραιο");
        num = sc.nextInt();

        abs = num >= 0 ? num : -num;
        System.out.println("Το απόλυτο του num είναι " + abs);
        // if(num >= 0) {
        //    abs = num;
        //    System.out.printf("Το απόλυτο του αριθμού είνα %d", abs);
        // } else {
        //    abs = -num;
        //    System.out.printf("Το απόλυτο του αριθμού είνα %d", abs);
        // }
    }
}

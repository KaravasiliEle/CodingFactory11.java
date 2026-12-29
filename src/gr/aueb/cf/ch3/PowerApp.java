package gr.aueb.cf.ch3;


import java.util.Scanner;

/**
 * Υπολογίζει το base*power. Ο χρήστης εισάγει
 * το base και το power και το πρόγραμμα υπολογίζει
 * το base*power και εκτυπώνει το αποτέλεσμα.
 */
public class PowerApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 1; //Επειδή έχουμε πολλαπλασιασμό
        int i = 1;

        System.out.println("Εισάγετε base και power");
        base = sc.nextInt();
        power = sc.nextInt();

        while (i <= power) { // power επαναλήψεις
            result *= base; // result = result * base, to *= είναι τελεστής σύντμησης
            i++;
        }

        System.out.printf("%d^%d = %d\n", base, power, result);
    }
}

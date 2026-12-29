package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο που αντιστοιχεί σε ώρες
 * (hours). Το πρόγραμμα μετρατρέπει σε λεπτά (mins)
 * και δευτερόλεπτα (seconds) και τα εκτυπώνει
 */
public class HoursToMinSec {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int inputHours = 0;
        int minsPerHour = 60;
        int secPerHour = 3600;

        System.out.println("Εισάγετε τη διάρκεια σε ώρες");
        inputHours = in.nextInt();
        minsPerHour = inputHours * minsPerHour;
        secPerHour = inputHours * secPerHour;

        System.out.printf("Η ώρα σε λεπτά είναι: %d και η ώρα σε δευτερόλεπτα είναι: %d\n", minsPerHour, secPerHour);


    }
}

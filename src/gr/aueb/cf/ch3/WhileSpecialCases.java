package gr.aueb.cf.ch3;

import java.util.Arrays;

/**
 * Special cases of while
 * 1. Zero interations
 * 2. One interation
 * 3. Eternal loop
 */
public class WhileSpecialCases {

    public static void main(String[] args) {
        int i = 1;

        //Zero interations
        while (i <= 0) {
            System.out.println("Δεν μπαίνει στη while");
            i++;
        }

        // One nteration
        while (i <= 1) {
            System.out.println("Μόνο μία");
            i++;
        }

        while (true) {
            System.out.println("Είναι ατέρμονο loop!");
        }

    }
}

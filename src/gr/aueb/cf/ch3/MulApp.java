package gr.aueb.cf.ch3;


import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο και το πρόγραμμα
 * υπολογίζει το γινόμενο 1 * 2 * 3....* n
 */
public class MulApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = 0;
        int mul = 1;
        int i = 1;

        System.out.println("Εισάγετε έναν ακέραιο για να υπολογίσετε το γινόμενο");
        num = sc.nextInt();

        while (i <= num) {
            mul = mul * i;
            i++;

        }
        System.out.println("Το γινόμενο είναι: " + mul);
    }
}

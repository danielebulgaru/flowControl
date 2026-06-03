package esercizio3;

import java.util.Scanner;

public class esercizio3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String testo;

        while (true) {
            System.out.print("Inserisci una stringa (q per uscire): ");
            testo = input.nextLine();

            if (testo.equals("q")) {
                break;
            }

            for (int i = 0; i < testo.length(); i++) {
                System.out.print(testo.charAt(i));

                if (i < testo.length() - 1) {
                    System.out.print(",");
                }
            }

            System.out.println();
        }

        System.out.println("Programma terminato.");
    }
}

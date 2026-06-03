package esercizio4;

import java.util.Scanner;

public class esercizio4 {

    public static String countdown(int secondi) {

        if (secondi < 0) {
            secondi = -secondi;
        }

        if (secondi > 20) {
            secondi = 20;
        }

        String report = "";

        for (int i = secondi; i >= 1; i--) {

            if (i % 2 == 0) {
                report = report + "[OK] Secondo " + i + "\n";
            } else {
                report = report + "[CHECK] Secondo " + i + "\n";
            }

            if (i == 10) {
                report = report + "--- SEPARAZIONE STADIO ---\n";
            }
        }

        return report;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Inserisci i secondi: ");
        int secondi = input.nextInt();

        System.out.println(countdown(secondi));
    }
}

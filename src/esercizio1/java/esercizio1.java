package esercizio1.java;

public class esercizio1 {


    public static boolean stringaPariDispari(String testo) {
        return testo.length() % 2 == 0;
    }


    public static boolean annoBisestile(int anno) {
        if (anno % 400 == 0) {
            return true;
        } else if (anno % 100 == 0) {
            return false;
        } else {
            return anno % 4 == 0;
        }
    }

    public static void main(String[] args) {

        String frase = "Oggi ho imparato i loops";
        System.out.println("La stringa \"" + frase + "\" ha un numero di caratteri pari? "
                + stringaPariDispari(frase));

        int anno = 2029;
        System.out.println("L'anno " + anno + " è bisestile? "
                + annoBisestile(anno));
    }
}

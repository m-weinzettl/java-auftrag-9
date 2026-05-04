import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String vokale = "aeiouAEIOU";
        String konsonanten = "bcdfghjklmnpqrstvwxyzBCDFGHJKLMNPQRSTVWXYZ";
        String satzzeichen = "!?.,:-_&";

        int v_anz = 0, k_anz = 0, s_anz = 0, l_anz = 0;

        System.out.println("Geben Sie einen längeren Text ein (bestätigen mit Enter):");

        String text = scanner.nextLine();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (c == ' ') {
                l_anz++;
            }

            else if (vokale.indexOf(c) != -1) {
                v_anz++;
            }
            else if (konsonanten.indexOf(c) != -1) {
                k_anz++;
            }
            else if (satzzeichen.indexOf(c) != -1) {
                s_anz++;
            }
        }

        System.out.println("Auswertung: ");
        System.out.println("Vokale:       " + v_anz);
        System.out.println("Konsonanten:  " + k_anz);
        System.out.println("Satzzeichen:  " + s_anz);
        System.out.println("Leerzeichen:  " + l_anz);
        System.out.println("Gesamtlänge:  " + text.length());
    }
}
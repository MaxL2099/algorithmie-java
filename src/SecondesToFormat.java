//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class SecondesToFormat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Saisie de la première durée ---
        System.out.println("Entrez la première durée (en secondes) :");
        long sec1 = sc.nextLong();
        System.out.println("La première durée est de : " + formatDuree(sec1));

        // --- Saisie de la deuxième durée ---
        System.out.println("\nEntrez la deuxième durée (en secondes) :");
        long sec2 = sc.nextLong();
        System.out.println("La deuxième durée est de : " + formatDuree(sec2));

        // --- Calcul de la différence ---
        long diffSecondes = Math.abs(sec1 - sec2);

        // --- Affichage du résultat ---
        System.out.println("\nLa différence exacte est de :");
        System.out.println(formatDuree(diffSecondes));

        sc.close();
    }

    /**
     * Cette méthode prend des secondes et renvoie une chaîne de caractères (String)
     * formatée en Jours, Heures, Minutes, Secondes.
     */
    public static String formatDuree(long totalSecondes) {
        long j = totalSecondes / 86400;
        long resteJ = totalSecondes % 86400;

        long h = resteJ / 3600;
        long resteH = resteJ % 3600;

        long m = resteH / 60;
        long s = resteH % 60;

        return j + " jours, " + h + " heures, " + m + " minutes et " + s + " secondes.";
    }
}
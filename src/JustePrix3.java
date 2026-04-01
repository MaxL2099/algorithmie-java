import java.util.concurrent.ThreadLocalRandom;
import java.util.Scanner;

public class JustePrix3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String difficulte;
        int tryCount;
        char veutEncoreJouer = 'o';
        int nombreAleatoire;
        int nombreJoueur;
        int nombreTentatives = 0;
        System.out.println("Juste prix ! Devinez un nombre et je vous dirai si c'est plus ou moins. Choississez la difficulté : \n-'Facile'\n-'Moyen'\n-'Difficile'");
        while (veutEncoreJouer == 'o') {
        difficulte = sc.next().toLowerCase();
            int nbDifficulte = 10;
            switch (difficulte) {
                case "facile":
                    tryCount = 3;
                case "moyen":
                    nbDifficulte = 100;
                    tryCount = 10;
                    break;
                case "difficile":
                    nbDifficulte = 1000;
                    tryCount = 10;
                    break;
                default:
                    while (!difficulte.equalsIgnoreCase("facile") && !difficulte.equalsIgnoreCase("moyen") && !difficulte.equalsIgnoreCase("difficile")) {
                        System.out.println("Veuillez entrer une difficulté valide: \n-'Facile'\n-'Moyen'\n-'Difficile'");
                        difficulte = sc.nextLine().toLowerCase();
                    }
                    break;
            }
            nombreAleatoire = ThreadLocalRandom.current().nextInt(1, nbDifficulte);
            System.out.println("Veuillez entrer un nombre entre 1 et " + nbDifficulte + ".");
            do {
                nombreJoueur = sc.nextInt();
                nombreTentatives++;
                if (nombreJoueur < 1 || nombreJoueur > nbDifficulte) {
                    System.out.println("Veuillez entrer un nombre valide entre 1 et " + nbDifficulte + ".");
                    nombreJoueur = sc.nextInt();
                } else if (nombreJoueur < nbDifficulte) {
                    if (nombreJoueur < nombreAleatoire) {
                        System.out.println("C'est plus !");
                    } else if (nombreJoueur > nombreAleatoire) {
                        System.out.println("C'est moins !");
                    } else {
                        System.out.println("Vous avez trouvé en " + nombreTentatives + " tentative(s) !!");
                    }
                } else {
                    System.out.println("Veuillez entrer un nombre valide.");
                    nombreJoueur = sc.nextInt();
                }
            } while (nombreJoueur != nombreAleatoire);
            System.out.println("Voulez-vous rejouer ? 'o' pour oui, 'n' pour non");
            veutEncoreJouer = sc.next().charAt(0);
            if (veutEncoreJouer == 'o') {
                System.out.println("Choississez la difficulté : \n-'Facile'\n-'Moyen'\n-'Difficile'");
            }
            else if (veutEncoreJouer == 'n') {
                System.out.println("Merci d'avoir joué.");
            }
            else {
                System.out.println("Veuillez entrer un caractère valide. 'o' pour oui ou 'n' pour non.");
                veutEncoreJouer = sc.next().charAt(0);
            }
        }
    }
}
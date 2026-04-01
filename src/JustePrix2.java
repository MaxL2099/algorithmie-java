import java.util.concurrent.ThreadLocalRandom;
import java.util.Scanner;

public class JustePrix2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nombreAleatoire = ThreadLocalRandom.current().nextInt(1, 1001);
        int nombreJoueur;
        int nombreTentatives = 0;
        System.out.println("Juste prix ! Devinez un nombre entre 1 et 1000 et je vous dirai si c'est plus ou moins.");
        do {
            nombreJoueur = sc.nextInt();
            nombreTentatives++;
            if (nombreJoueur < 1 || nombreJoueur > 1000) {
                System.out.println("Veuillez entrer un nombre entre 1 et 1000");
                nombreJoueur = sc.nextInt();
            }
            else if (nombreJoueur > 1 && nombreJoueur < 1000) {
                if (nombreJoueur < nombreAleatoire) {
                    System.out.println("C'est plus !");
                }
                else if (nombreJoueur > nombreAleatoire) {
                    System.out.println("C'est moins !");
                }
                else {
                    System.out.println("Vous avez trouvé en " + nombreTentatives + " tentatives !!");
                }
            }
            else {
                System.out.println("Veuillez entrer un nombre valide.");
                nombreJoueur = sc.nextInt();
            }
        } while (nombreJoueur != nombreAleatoire);
    }
}
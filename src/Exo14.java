import java.util.Scanner;

public class Exo14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int stockBalle = 5;
        char pret;
        while (stockBalle > 0) {
            System.out.println("Êtes-vous prêt ? -> 'y' pour oui / 'n' pour non");
            pret = sc.next().charAt(0);
            if (pret == 'y') {
                System.out.println("Balle lancée !");
                stockBalle--;
                System.out.println("Il reste " + stockBalle + " balles.");
                }
            else if (pret == 'n') {
            System.out.println("J'attends que vous soyez prêt");
            }
            else {
                System.out.println("Veuillez entrer seulement 'y' ou 'n'.");
            }
        }
        System.out.println("Il n'y a plus de balles.");
    }
}
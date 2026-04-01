import java.util.Scanner;

public class Exo19et20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nombre;
        int reponse = 1;
        int increment = 0;
        int exposant;
        System.out.println("Veuillez insérer le nombre à multiplier de manière exponentielle.");
        nombre = sc.nextInt();
        System.out.println("Veuillez insérer l'exposant.");
        exposant = sc.nextInt();
        do {
            reponse = reponse * nombre;
            increment++;
        } while (increment < exposant);
        System.out.println("La réponse est : " + reponse);
    }
}

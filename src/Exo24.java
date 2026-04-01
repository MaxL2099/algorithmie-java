import java.util.Scanner;

public class Exo24 {
    public static void main(String[] args) {
        System.out.println("Veuillez entrer le nombre de joueurs (10 max.)");
        Scanner sc = new Scanner(System.in);
        int nombreJoueurs = sc.nextInt();
        int score;
        int total = 0;
        int moyenne;
        while (nombreJoueurs > 10 || nombreJoueurs < 1) {
            System.out.println("Veuillez entrer un nombre valide de 10 joueurs max.");
            nombreJoueurs = sc.nextInt();
        }
        int[] scores = new int[nombreJoueurs];
        for(int i = 0; i < scores.length; i++)
        {
            System.out.println("Entrez le score du joueur " + (i+1) + ".");
            score = sc.nextInt();
            scores[i] = score;
            total = total + scores[i];
        }
        moyenne = total/scores.length;
        System.out.println("Le score moyen est de " + moyenne + ".");
    }
}

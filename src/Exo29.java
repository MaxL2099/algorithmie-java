import java.util.Scanner;
import java.util.Arrays;

public class Exo29 {
    public static void main(String[] args) {
        String direction = "a";
        Scanner sc = new Scanner(System.in);
        String[] monTableau = {"p", "c", "c", "c", "c", "c", "c", "c", "c"};
        System.out.println("Déplacez le pion à gauche ou à droite par 'd' ou 'g'. Vous pouvez aussi stopper par 'q'");
        int i = 0;
        while (direction != "q") {
                System.out.println(Arrays.toString(monTableau));
                direction = sc.nextLine();
                if (direction.equals("d")) {
                        if (i == (monTableau.length - 1)) {
                            System.out.println("Vous ne pouvez pas aller plus à droite.");
                        }
                        else {
                            monTableau[i+1] = "p";
                            monTableau[i] = "c";
                            i++;
                        }
                }
                if (direction.equals("g")) {
                        if (i <= 0) {
                            System.out.println("Vous ne pouvez pas aller plus à gauche.");
                        }
                        else {
                            monTableau[i-1] = "p";
                            monTableau[i] = "c";
                            i--;
                        }
                }
        }
    }
}
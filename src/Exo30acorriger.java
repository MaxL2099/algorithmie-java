import java.util.Scanner;
import java.util.Arrays;
//les corrections sont sur le moodle
public class Exo30acorriger {
    public static void main(String[] args) {
        System.out.println("Saisissez 6 entiers.");
        int[] monTableau = {1, 50, 100, 100, 200, 250};
        int nombreRecherche = 0;
        int[] tableauFinal = new int[monTableau.length + 1];
        Scanner sc = new Scanner(System.in);
        /*for (int i = 0; i < monTableau.length; i++) {
            monTableau[i] = sc.nextInt();
        }*/
        System.out.println("Tapez le nombre à rechercher.");
        nombreRecherche = sc.nextInt();
        boolean bon = true;
        for (int i = 0; i < monTableau.length; i++) {
            if (i == 0) {
                if (nombreRecherche <= monTableau[i]) {
                    if (bon) {
                        tableauFinal[i] = nombreRecherche;
                        tableauFinal[i+1] = monTableau[i];
                        bon = false;
                    }
                }
            }
            else if (i == monTableau.length-1) {
                    if (bon) {
                        tableauFinal[i + 1] = nombreRecherche;
                        tableauFinal[i] = monTableau[i];
                        bon = false;
                    }
            }
            else if (nombreRecherche > monTableau[i] && nombreRecherche < monTableau[i + 1]) {
                if (bon) {
                    tableauFinal[i+1] = nombreRecherche;
                    tableauFinal[i] = monTableau[i];
                    bon = false;
                }
            }
            else if (nombreRecherche == monTableau[i]) {
                if (bon) {
                    tableauFinal[i] = nombreRecherche;
                    tableauFinal[i+1] = monTableau[i];
                    bon = false;
                }
            }
            if (bon) {
                tableauFinal[i] = monTableau[i];
            }
            else if (bon == false && tableauFinal[i] != monTableau[i]) {
                tableauFinal[i+1] = monTableau[i];
            }
        }
        System.out.println(Arrays.toString(tableauFinal));
    }
}

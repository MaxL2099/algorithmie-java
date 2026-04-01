import java.util.Random;
import java.util.Scanner;

public class Mastermind {
    static final int LARGEUR = 4;
    static final int HAUTEUR = 12;
    static final char[] couleursDispos = {'B', 'J', 'N', 'R', 'V', 'M'};

    private static boolean[] dejaUtilise = new boolean[LARGEUR];
    private static String[][] couleurs = new String[HAUTEUR][LARGEUR];
    private static char[] couleursCachees = new char[LARGEUR];
    private static char[] couleursEcrites = new char[LARGEUR];
    private static Boolean partieTerminee = false;
    private static int nbDeBons;
    private static int nbDebonsMalPlaces;
    private static int tour = 0;
    private static Scanner sc = new Scanner(System.in);
    private static String essai;
    private static Random couleurRandom = new Random();
    private static String[] bonsEtBonsMalPlaces = new String[HAUTEUR];

    public static void main(String[] args) {
        System.out.println("Bienvenue au mastermind ! Les couleurs sont B, J, N, R, V et M. Vous avez 12 essais (12 lignes) pour réussir.");
        System.out.println("Le nombre de bonnes couleurs bien placées sont représentées par des 🔴 et les bonnes couleurs mal placées par des ⚪");
        System.out.println("Pour jouer, tapez par exemple BVMJ sans espace et ensuite Entrer.");
        genererCouleursCachees();

        while (!partieTerminee) {
            affichage();
            essai = sc.nextLine().toUpperCase();
            nbDeBons = 0;
            nbDebonsMalPlaces = 0;
            dejaUtilise = new boolean[LARGEUR];

            //Voir si on tape le bon format
            while (!essaiValide()) {
                System.out.println("Mauvais format ! Tapez par exemple BVMJ.");
                essai = sc.nextLine().toUpperCase();
            }
            //On met ce qu'on écrit dans des variables
            couleursEcrites[0]  = essai.charAt(0);
            couleursEcrites[1]  = essai.charAt(1);
            couleursEcrites[2] = essai.charAt(2);
            couleursEcrites[3] = essai.charAt(3);


            // Boucle pour voir les bons bien placés

            for (int i = 0; i < couleursEcrites.length; i++) {
                if (couleursEcrites[i] == couleursCachees[i]) {
                    nbDeBons++;
                    dejaUtilise[i] = true;
                }
            }

            //Boucle pour voir les bons mal placés

            for (int i = 0; i < LARGEUR; i++) {
                if (couleursEcrites[i] == couleursCachees[i]) continue;
                for (int j = 0; j < LARGEUR; j++) {
                    if (!dejaUtilise[j] && couleursEcrites[i] == couleursCachees[j]) {
                        nbDebonsMalPlaces++;
                        dejaUtilise[j] = true;
                        break;
                    }
                }
            }

            // ajouter les bons mal placés et les bons dans un tableau pour les afficher plus tard dans affichage()
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < nbDeBons; i++) sb.append("🔴");
            for (int i = 0; i < nbDebonsMalPlaces; i++) sb.append("⚪");
            bonsEtBonsMalPlaces[tour] = sb.toString();
            // on passe au tour suivant (jusqu'à 12).
            tour++;
            // si on a 4 bons c'est gagné
            if (nbDeBons == 4) {
                partieTerminee = true;
                System.out.println("Vous avez trouvé !! Bravooo 🎉");
            }
            // si on atteint le tour sans avoir les 4 bons, c'est raté
            else if (tour == 12) {
                partieTerminee = true;
                affichage();
                System.out.println("Vous avez perdu, so sad 😢 La réponse était : " + new String(couleursCachees));
            }
        }
    }

    public static void affichage() {
        System.out.println();
        System.out.println("Les couleurs disponibles sont B, J, N, R, V et M.");
        //boucle pour écrire le tableau avec des "."
        for (int i = 0; i < couleurs.length; i++) {
            for (int j = 0; j < couleurs[i].length; j++) {
                if (tour == 0) {
                    couleurs[i][j] = ".";
                }
                //on remplace les "." par les valeurs écrites à la ligne qui correspond au tour de jeu actuel
                else {
                    couleurs[tour-1][j] = String.valueOf(couleursEcrites[j]);
                }
                System.out.print(couleurs[i][j] + " ");
            }
            //s'il y a des bons ou/et des bons mal placés, on rajoute les ronds rouges et blancs à coté de la ligne
            if (bonsEtBonsMalPlaces[i] != null) {
                System.out.println(bonsEtBonsMalPlaces[i]);
            } else {
                System.out.println();
            }
        }
        System.out.println("    ");
    }

    public static void genererCouleursCachees() {
        //boucle pour générer les nombres aléatoires en ne prenant que parmis les couleurs disponibles
        for (int i = 0; i < couleursCachees.length; i++) {
            couleursCachees[i] = couleursDispos[couleurRandom.nextInt(couleursDispos.length)];
        }
        System.out.println();
    }

    public static boolean essaiValide() {
        //voir si on écrit dans un bon format
        if (essai.length() != 4) return false;
        for (int i = 0; i < essai.length(); i++) {
            char c = essai.charAt(i);
            if (c != 'B' && c != 'J' && c != 'N' && c != 'R' && c != 'V' && c != 'M') {
                return false;
            }
        }
        return true;
    }
}


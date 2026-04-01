import java.util.Scanner;

public class Exo26 {
    public static void main(String[] args) {
        System.out.println("Saisissez 6 entiers.");
        int[] monTableau = new int[6];
        int plusPetitNombre = Integer.MAX_VALUE;
        int[] tableauCroissant = new int[monTableau.length];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < monTableau.length; i++) {
            monTableau[i] = sc.nextInt();
        }

        for (int i = 0; i < tableauCroissant.length; i++) {
            //
            //regarde chaque élément de mon tableau pour voir quel est le plus petit nombre
            //
            for (int j = 0; j < monTableau.length; j++) {
                if (monTableau[j] <= plusPetitNombre) {
                    plusPetitNombre = monTableau[j];
                }
            }
            //
            //regarde les endroits de mon tableau ou il y a le plus petit nombre, et dès qu'on le trouve on le transforme en MAX_VALUE
            //
            boolean bon = true;
            for (int j = 0; j < monTableau.length; j++){
                if (monTableau[j] == plusPetitNombre && bon) {
                    monTableau[j] = Integer.MAX_VALUE;
                    bon = false;
                }
            }
            tableauCroissant[i] = plusPetitNombre;
            plusPetitNombre = Integer.MAX_VALUE;
        }

        for(int element : monTableau) {
            System.out.println(element);
        }
        System.out.println("Deuxième tableau");
        for(int element : tableauCroissant) {
            System.out.println(element);
        }
    }
}
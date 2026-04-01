import java.util.Scanner;

public class Exo25 {
    public static void main(String[] args) {
        System.out.println("Saisissez 6 entiers.");
        int[] monTableau = new int[6];
        int[] tableauInverse = new int[monTableau.length];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < monTableau.length; i++) {
            monTableau[i] = sc.nextInt();
        }
        for (int i = 0; i < monTableau.length; i++) {
            tableauInverse[i] = monTableau[monTableau.length - 1 - i];
        }
        for(int element : monTableau) {
            System.out.println(element);
        }
        for(int element : tableauInverse) {
            System.out.println(element);
        }
    }
}

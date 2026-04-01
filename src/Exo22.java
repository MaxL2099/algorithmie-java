import java.util.Scanner;

public class Exo22 {
    public static void main(String[] args) {
        System.out.println("Saisissez 6 entiers.");
        int[] monTableau = new int[6];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < monTableau.length; i++) {
            monTableau[i] = sc.nextInt();
        }
        for(int element : monTableau)
        {
            System.out.println(element);
        }
    }
}

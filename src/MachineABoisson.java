import java.util.Scanner;

public class MachineABoisson {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nbCoca = 3;
        int nbFanta = 3;
        int nbSprite = 3;
        int codeBoisson;
        char encoreEnvie;

        do {
            System.out.println("Entrez le code boisson : 1 pour Coca, 2 pour Fanta et 3 pour Sprite");
            codeBoisson = sc.nextInt();
            switch (codeBoisson) {
                case 1:
                    if (nbCoca > 0) {
                        nbCoca--;
                        System.out.println("Voici votre Coca. Il en reste " + nbCoca + ".");
                    }
                    else {
                        System.out.println("Il n'y a plus de Coca.");
                    }
                    break;
                case 2:
                    if (nbFanta > 0) {
                        nbFanta--;
                        System.out.println("Voici votre Fanta. Il en reste " + nbFanta + ".");
                    }
                    else {
                        System.out.println("Il n'y a plus de Fanta.");
                    }
                    break;
                case 3:
                    if (nbSprite > 0) {
                        nbSprite--;
                        System.out.println("Voici votre Sprite. Il en reste " + nbSprite + ".");
                    }
                    else {
                        System.out.println("Il n'y a plus de Sprite.");
                    }
                    break;
            }
            System.out.println("Voulez-vous une autre boisson ? y -> oui et n -> non");
            encoreEnvie = sc.next().charAt(0);
        } while (encoreEnvie == 'y');
    }
}

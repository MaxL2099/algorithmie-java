public class ExoNombrePremier {
    public static void main(String[] args) {

        int count = 0;      // combien de nombres premiers trouvés
        int number = 2;     // on commence à tester à partir de 2
        int nombresPremiers[] = new int[100];

        while (count < 100000) {

            boolean estPremier = true;
            int nbDeDivisbles = 0;
            for (int i = 1; i <= number; i++) {
                if (number % i == 0) {
                    nbDeDivisbles++;
                    if (nbDeDivisbles > 2) {
                        estPremier = false;
                        break;
                    }
                }
            }

            if (estPremier) {
                System.out.println(number);
                count++;
            }

            number++;
        }
    }
}
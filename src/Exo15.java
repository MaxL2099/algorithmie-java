public class Exo15 {
    public static void main(String[] args) {
        int numeroTable = 1;
        int multiple = 1;
        while (numeroTable <= 9) {
            while (multiple <= 10) {
                System.out.println(numeroTable * multiple);
                multiple++;
            }
            numeroTable++;
            multiple = 1;
        }
    }
}
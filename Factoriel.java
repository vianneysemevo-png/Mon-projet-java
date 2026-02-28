public class Factoriel {

    public static void main(String[] args) {
        
        int n = 5;  // entier déclaré
        long factoriel = 1;

        for (int i = 1; i <= n; i++) {
            factoriel = factoriel * i;
        }

        System.out.println("Le factoriel de " + n + " est : " + factoriel);
    }
}


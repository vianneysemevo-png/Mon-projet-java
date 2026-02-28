import java.util.Scanner;

public class Informations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez votre prénom : ");
        String prenom = sc.nextLine();

        System.out.print("Entrez votre âge : ");
        int age = sc.nextInt();

        System.out.print("Entrez votre taille (en mètre) : ");
        double taille = sc.nextDouble();

        System.out.println("\nBienvenue " + prenom);
        System.out.println("Vous avez " + age + " ans");
        System.out.println("Vous mesurez " + taille + " m");

        sc.close();
    }
}
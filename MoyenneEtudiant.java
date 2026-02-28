import java.util.Scanner;

public class MoyenneEtudiant {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la note 1 : ");
        double note1 = sc.nextDouble();

        System.out.print("Entrez la note 2 : ");
        double note2 = sc.nextDouble();

        System.out.print("Entrez la note 3 : ");
        double note3 = sc.nextDouble();

        double moyenne = (note1 + note2 + note3) / 3;

        System.out.println("La moyenne est : " + moyenne);

        if (moyenne >= 10) {
            System.out.println("Admis");

            if (moyenne >= 16) {
                System.out.println("Mention Très Bien");
            } else if (moyenne >= 14) {
                System.out.println("Mention Bien");
            } else if (moyenne >= 12) {
                System.out.println("Mention Assez Bien");
            } else {
                System.out.println("Passable");
            }

        } else {
            System.out.println("Ajourné");
        }

        sc.close();
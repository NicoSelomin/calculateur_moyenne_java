package calculateur_moyenne_java;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nom : ");
        String prenom = scanner.nextLine();

        System.out.print("Note 1 : ");
        double note1 = scanner.nextDouble();

        System.out.print("Note 2 : ");
        double note2 = scanner.nextDouble();

        System.out.print("Note 3 : ");
        double note3 = scanner.nextDouble();

        calculerMoyenne(prenom, note1, note2, note3);

        scanner.close();
    }

    public static void calculerMoyenne(String prenom, double note1, double note2, double note3) {

        double somme = note1 + note2 + note3;
        double moyenne = somme / 3;

        String appreciation;

        if (moyenne >= 18) {
            appreciation = "Excellent";
        } else if (moyenne >= 16) {
            appreciation = "Très Bien";
        } else if (moyenne >= 14) {
            appreciation = "Bien";
        } else if (moyenne >= 12) {
            appreciation = "Assez Bien";
        } else if (moyenne >= 10) {
            appreciation = "Passable";
        } else if (moyenne >= 8) {
            appreciation = "Insuffisant";
        } else {
            appreciation = "Très Faible";
        }

        System.out.println("\n----- RÉSULTAT -----");
        System.out.println("Nom : " + prenom);
        System.out.println("Note 1 : " + note1);
        System.out.println("Note 2 : " + note2);
        System.out.println("Note 3 : " + note3);
        System.out.println("Moyenne : %.2f%n" + moyenne);
        System.out.println("Appréciation : " + appreciation);
    }
}

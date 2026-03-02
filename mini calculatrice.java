import java.util.Scanner;

public class Calculatrice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez le premier nombre : ");
        double a = scanner.nextDouble();

        System.out.print("Entrez le deuxième nombre : ");
        double b = scanner.nextDouble();

        System.out.print("Choisissez une opération (+, -, *, /, %) : ");
        char op = scanner.next().charAt(0);
        scanner.close();

        double resultat = 0;
        switch (op) {
            case '+':
                resultat = a + b;
                break;
            case '-':
                resultat = a - b;
                break;
            case '*':
                resultat = a * b;
                break;
            case '/':
                if (b != 0) {
                    resultat = a / b;
                } else {
                    System.out.println("Division par zéro impossible !");
                    return;
                }
                break;
            case '%':
                if (b != 0) {
                    resultat = a % b;
                } else {
                    System.out.println("Modulo par zéro impossible !");
                    return;
                }
                break;
            default:
                System.out.println("Opération invalide !");
                return;
        }

        System.out.println(a + " " + op + " " + b + " = " + resultat);
    }
}
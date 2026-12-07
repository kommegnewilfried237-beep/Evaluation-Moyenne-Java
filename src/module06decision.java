import java.util.Scanner;

public class module06decision {
    public static void main(String[] arg) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("entrez votre moyenne : ");
        double moyenne = scanner.nextDouble();
            if(moyenne > 0 && moyenne < 10) {
                System.out.println("REFUSE(E)");
            } else if(moyenne < 20 && moyenne >= 10){
                System.out.println("ADMIS(E)");
            } else {
                System.out.println("moyenne invalide");
            }
            
    }
}
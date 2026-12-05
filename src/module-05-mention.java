import java.util.Scanner;

public class module05mention {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("entrez votre moyenne : ");
        double moyenne = scanner.nextDouble();
            if(moyenne < 10) {
                System.out.println("ajourne");
            } else if(moyenne >= 10 && moyenne < 12) {
                System.out.println("passable");
            } else if(moyenne >= 12 && moyenne < 14) {
                System.out.println("assez-bien");
            } else if(moyenne >= 14 && moyenne < 16) {
                System.out.println("bien");
            } else if(moyenne >= 16 && moyenne < 20) {
                System.out.println("tres-bien");
            } else {
                System.out.println("erreur");
            }
            
    }
}

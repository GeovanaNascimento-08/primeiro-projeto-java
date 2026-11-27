import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner lerScanner = new Scanner(System.in);

        double nota;
        System.out.println("Digite sua nota:");
        nota = lerScanner.nextDouble();

        System.out.println(classificar(nota));
    }
    public static String classificar(double nota){
     if (nota < 5 && nota >= 0){
         return "Você está reprovado!";
     } else if (nota >= 5 && nota < 7 ){
         return "Você está de recuperação";
     } else if (nota >= 7 && nota <= 10){
         return "Parabéns!";
     } else {
         return "Número inválido ";
     }

    }
}


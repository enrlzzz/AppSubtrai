package appsubtrai;

import java.util.Scanner;

public class AppSubtrai {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Bem vindo(a) ao AppSubtrai!");
        System.out.println("Digite dois numeros para serem subtraidos.");
        
        System.out.println("Digite o primeiro numero: ");
        int num1 = scanner.nextInt();
        
        System.out.println("Digite o segundo numero: ");
        int num2 = scanner.nextInt();
        
        int sub = num1 - num2;
        
        System.out.println("A subtracao dos dois numeros e: " + sub);
    }
    
}

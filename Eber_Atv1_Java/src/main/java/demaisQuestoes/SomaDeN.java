package demaisQuestoes;

import java.util.Scanner;

public class SomaDeN {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int soma = 0;
        System.out.print("Quantos numeros voce quer Somar? : ");
        int n = in.nextInt();
        for (int i=1 ; i <= n ; i++){
            System.out.print("Escreva o numero: ");
            int j = in.nextInt();
            soma = soma + j;
        }
        System.out.println("CALCULO: " + soma);
    }
}

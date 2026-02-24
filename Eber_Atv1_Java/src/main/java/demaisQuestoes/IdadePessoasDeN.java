package demaisQuestoes;

import java.util.Scanner;

public class IdadePessoasDeN {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int soma = 0;
        System.out.print("Quantos pessoas voce quer saber se e de maior? : ");
        int n = in.nextInt();
        for (int i=1 ; i <= n ; i++){
            System.out.print("Escreva a idade: ");
            int idade = in.nextInt();
            if (idade >= 18){
                soma = soma + 1;
            }
        }
        System.out.println("PESSOAS MAIORES DE IDADE: " + soma);
    }
}

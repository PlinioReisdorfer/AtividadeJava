package demaisQuestoes;

import java.util.Scanner;

public class Expoenciaçao {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int exp = 1;
        System.out.print("escreva a base : ");
        int b = in.nextInt();
        System.out.print("escreva a expoente : ");
        int e = in.nextInt();
        for (int i=0 ; i < e ; i++){
            exp *= b;
        }
        System.out.println("CALCULO: " + exp);
    }
}

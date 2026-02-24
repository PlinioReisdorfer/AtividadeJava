package questoes_basicas;

import java.util.Scanner;

public class PositivoNegativo {
    public static void main(String[] args) {
        int n;
        Scanner in = new Scanner(System.in);
        System.out.print("valor: ");
        n = in.nextInt();
        if (n >= 0 || n == 0){
            System.out.println("positivo");
        } else{
            System.out.println("negativo");
        }
    }
}

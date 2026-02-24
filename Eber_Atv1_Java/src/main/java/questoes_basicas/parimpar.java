package questoes_basicas;

import java.util.Scanner;

public class Parimpar {
    public static void main(String[] args) {
        int n;
        Scanner in = new Scanner(System.in);
        System.out.print("valor: ");
        n = in.nextInt();
        if (n % 2 == 0 || n == 0){
            System.out.println("par");
        } else{
            System.out.println("impar");
        }
    }
}
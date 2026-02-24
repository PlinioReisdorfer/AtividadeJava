package questoes_basicas;

import java.util.Scanner;

public class Indic {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("peso:");
        float peso = in.nextFloat();
        System.out.print("altura(em metros):");
        float altura = in.nextFloat();
        float imc = peso/(altura*altura);
        System.out.println("==IMC==");
        System.out.println("imc:" + imc);
    }
}

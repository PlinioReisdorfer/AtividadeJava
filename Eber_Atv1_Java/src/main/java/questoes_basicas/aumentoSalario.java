package questoes_basicas;

import java.util.Scanner;

public class AumentoSalario {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("salario: ");
        float sal = in.nextFloat();
        System.out.print("aumento (numero inteiro): ");
        float aumento = in.nextFloat();
        aumento = aumento/100;
        sal = sal+(sal*aumento);
        System.out.println("Novo salario = " + sal);
    }
}

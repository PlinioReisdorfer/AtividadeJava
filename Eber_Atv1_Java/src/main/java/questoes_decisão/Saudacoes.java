package questoes_decisão;

import java.util.Scanner;

public class Saudacoes {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("==ESCOLHA QUAL O PERIODO DO DIA==");
        System.out.println("MANHA(m)");
        System.out.println("TARDE(t)");
        System.out.println("NOITE(n)");
        System.out.print("OPCAO: ");
        String op = in.nextLine();

        switch (op){
            case "m":
                System.out.println("Bom Dia");
                break;
            case "t":
                System.out.println("Boa Tarde");
                break;
            case "n":
                System.out.println("Boa Noite");
                break;
            default:
                System.out.println("Opcao invalida");
        }

    }
}

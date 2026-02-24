package questoes_decisão;

import java.util.Scanner;

public class VogalConsoante {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("escreva uma letra: ");
        String letra = in.nextLine();
        if( (letra.toUpperCase().equals("A")) || (letra.toUpperCase().equals("E")) || (letra.toUpperCase().equals("I")) || (letra.toUpperCase().equals("O")) || (letra.toUpperCase().equals("U")) ){
            System.out.println("letra: " + letra + " vogal");
        }else {
            System.out.println("letra: " + letra + " consoante");
        }
    }
}

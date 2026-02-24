package questoes_decisão;

import java.util.Scanner;

public class Notas2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Nota 1: ");
        float n1 = in.nextFloat();
        System.out.print("Nota 2: ");
        float n2 = in.nextFloat();
        System.out.print("Nota 3: ");
        float n3 = in.nextFloat();
        System.out.print("Nota 4: ");
        float n4 = in.nextFloat();
        float media = (n1+n2+n3+n4)/4;

        if(media >= 7){
            System.out.println("aprovado | nota: " + media);
        }else {
            System.out.println("reprovado | nota: " + media);
            System.out.println("apresente a nota do exame: ");
            float exame = in.nextFloat();
            media = (n1+n2+n3+n4+exame)/5;
            if(media >= 5){
                System.out.print("aprovado no exame | nota: " + media);
            }else{
                System.out.print("reprovado no exame | nota: " + media);
            }
        }
    }
}

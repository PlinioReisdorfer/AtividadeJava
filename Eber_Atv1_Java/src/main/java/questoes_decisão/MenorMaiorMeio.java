package questoes_decisão;

import java.util.Scanner;

public class MenorMaiorMeio {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("valor de x: ");
        int x = in.nextInt();
        System.out.print("valor de y: ");
        int y = in.nextInt();
        System.out.print("valor de z: ");
        int z = in.nextInt();

        if( (x > y && x > z) && (y > z) ){
            System.out.println("x maior");
            System.out.println("y intermediario");
            System.out.println("z menor");
        }
        else if ( (x > y && x > z) && (z > y) ){
            System.out.println("x maior");
            System.out.println("z intermediario");
            System.out.println("y menor");
        }
        else if ( (y > x && y > z) && (x > z) ){
            System.out.println("y maior");
            System.out.println("x intermediario");
            System.out.println("z menor");
        }
        else if ( (y > x && y > z) && (z > x) ){
            System.out.println("y maior");
            System.out.println("z intermediario");
            System.out.println("x menor");
        }
        else if ( (z > y && z > x) && (y > x) ){
            System.out.println("z maior");
            System.out.println("y intermediario");
            System.out.println("x menor");
        }
        else if ( (z > y && z > x) && (x > y) ){
            System.out.println("z maior");
            System.out.println("x intermediario");
            System.out.println("y menor");
        }
    }
}

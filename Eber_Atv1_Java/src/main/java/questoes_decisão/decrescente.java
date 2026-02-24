package questoes_decisão;

import java.util.Scanner;

public class Decrescente {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("valor 1: ");
        int x = in.nextInt();
        System.out.print("valor 2: ");
        int y = in.nextInt();
        System.out.print("valor 3: ");
        int z = in.nextInt();
        System.out.println("ORDEM DECRESCENTE");
        if( (x > y && x > z) && (y > z) ){
            System.out.println(x);
            System.out.println(y);
            System.out.println(z);
        }
        else if ( (x > y && x > z) && (z > y) ){
            System.out.println(x);
            System.out.println(z);
            System.out.println(y);
        }
        else if ( (y > x && y > z) && (x > z) ){
            System.out.println(y);
            System.out.println(x);
            System.out.println(z);
        }
        else if ( (y > x && y > z) && (z > x) ){
            System.out.println(y);
            System.out.println(z);
            System.out.println(x);
        }
        else if ( (z > y && z > x) && (y > x) ){
            System.out.println(z);
            System.out.println(y);
            System.out.println(x);
        }
        else if ( (z > y && z > x) && (x > y) ){
            System.out.println(z);
            System.out.println(x);
            System.out.println(y);
        }
    }
}

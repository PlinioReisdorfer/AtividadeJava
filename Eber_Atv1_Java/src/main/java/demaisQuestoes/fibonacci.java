package demaisQuestoes;

public class Fibonacci {
    public static void main(String[] args) {
        int a,b,c;
        a=1;
        b=0;
        c=0;

        for (int i = 1; i <= 15; i++){
            c = a+b;
            a = b;
            b = c;
            System.out.print(c + " " );
        }

    }
}

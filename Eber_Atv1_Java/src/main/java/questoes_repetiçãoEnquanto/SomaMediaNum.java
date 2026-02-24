package questoes_repetiçãoEnquanto;

public class SomaMediaNum {
    public static void main(String[] args) {
        int contador = 0;
        int c = 0;
        while (c < 5) {
            c++;
            if(c < 5){
                System.out.print(c + "+");
            } else{
                System.out.print(c+ "=");
            }
            contador = contador + c;

        }
        int media = contador/5;
        System.out.println("" + contador);
        System.out.print("media: " + media);
    }
}

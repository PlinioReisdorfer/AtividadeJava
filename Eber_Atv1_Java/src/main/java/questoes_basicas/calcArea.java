package questoes_basicas;

import java.util.Scanner;

public class CalcArea {
    public static void main(String[] args) {
        float lado, base, altura, raio, bmaior, bmenor;
        Scanner in = new Scanner(System.in);
        int op;
        System.out.println("Calculo de áreas. 1-Quadrado. 2-Retangulo. 3-Triangulo. 4-Circulo. 5-Trapezio");
        System.out.print("Escolha de 1 a 5: ");
        op = in.nextInt();
        switch (op) {
            case 1:
                System.out.print("valor de lado:");
                lado = in.nextFloat();
                System.out.println(Quadrado(lado));
                break;
            case 2:
                System.out.print("valor de base:");
                base = in.nextFloat();
                System.out.print("valor da altura:");
                altura = in.nextFloat();
                System.out.println(Retangulo(base, altura));
                break;
            case 3:
                System.out.print("valor de base:");
                base = in.nextFloat();
                System.out.print("valor da altura:");
                altura = in.nextFloat();
                System.out.println(Triangulo(base, altura));
                break;
            case 4:
                System.out.print("valor do raio:");
                raio = in.nextFloat();
                System.out.println(Circulo(raio));
                break;
            case 5:
                System.out.print("valor da base maior:");
                bmaior = in.nextFloat();
                System.out.print("valor da base menor:");
                bmenor = in.nextFloat();
                System.out.print("valor da altura:");
                altura = in.nextFloat();
                System.out.println(Trapezio(bmaior,bmenor,altura));
                break;
        
            default:
                break;
        }
    }
    public static float Quadrado(float lado){
        float quadrado;
        quadrado = lado*lado;
        return quadrado;
    }
    public static float Retangulo(float base, float altura){
        float retangulo;
        retangulo = base*altura;
        return retangulo;
    }
    public static float Triangulo(float base, float altura){
        float triangulo;
        triangulo = (base*altura)/2;
        return triangulo;
    }
    public static float Circulo(float raio){
        float circulo;
        circulo = (float) (Math.PI * (raio*raio));
        return circulo;
    }
    public static float Trapezio(float bmaior,float bmenor, float altura){
        float trapezio;
        trapezio = ((bmaior+bmenor)*altura)/2;
        return trapezio;
    }
}

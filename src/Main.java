
//@ADM12OCT2025 Triangulo
import java.util.Scanner;

public class Main {
public static Scanner in = new Scanner(System.in);
    public static double ladoA;
    public static double ladoB;
    public static double ladoC;

    //Menu principal
    public static void principal(){
      System.out.println("Bem-vindo à Calculadora de Triângulos.");
        do {

            System.out.println("Insira o lado A");
            ladoA = in.nextDouble();
            System.out.println("lado A= " + ladoA + "cm");
            System.out.println("Insira o lado B");
            ladoB = in.nextDouble();
            System.out.println("lado B= " + ladoB + "cm");
            System.out.println("Insira o lado C");
            ladoC = in.nextDouble();
            System.out.println("lado C= " + ladoC + "cm");

            if (ladoA + ladoB < ladoC || ladoA + ladoC < ladoB || ladoB + ladoC < ladoA) {
                System.out.println("A soma de quaisquer dois lados deve ser maio que o terceiro lado");
            }else{
                System.out.println("Opção A: Calcular a área do triângulo\nOpção B: Calcular os ângulos do triângulo");
               in.nextLine(); // limpa o buffer
                String menu = "";
                while (!menu.equalsIgnoreCase("A") && !menu.equalsIgnoreCase("B")){
                   // in.nextLine(); // limpa o buffer
                    menu = in.nextLine();
                    if (menu.equalsIgnoreCase("A")){
                        area();

                    }else if (menu.equalsIgnoreCase("B")){
                        angulos();
                    }else{
                        System.out.println("Opção invalidade. A resposta deve ser A ou B");
                    }
                }
            }
        } while (ladoA + ladoB < ladoC || ladoA + ladoC < ladoB || ladoB + ladoC < ladoA );

    }


    //metodo menu sair
    public static void sair(){
        System.out.println("Opção A: Realizar outra operação");
        System.out.println("Opção B:  Sair do programa");

        String menu = "";
        while (!menu.equalsIgnoreCase("A") || !menu.equalsIgnoreCase("B")){

            menu = in.nextLine();
            if (menu.equalsIgnoreCase("A")){
                principal();

            }else if (menu.equalsIgnoreCase("B")){
                System.out.println("Programa terminado pelo utilizador");
                System.exit(0);
            }else{
                System.out.println("Opção invalidade. A resposta deve ser A ou B");
            }
        }
    }


//metodo calcular área
    public static void area() {
        System.out.println("Calculo da área");

        double p;
        double area;


                p = (ladoA +ladoB + ladoC)/2;
                area = Math.sqrt(p * (p - ladoA)*(p - ladoB)*(p- ladoC));
                System.out.println("Área do tiângulo é de "+area+" cm");

                if (ladoA == ladoB && ladoB == ladoC){
                    System.out.println("O triângulo é equilátero (todos os lados iguais)");
                     sair();
                }else  if (ladoA == ladoB || ladoB == ladoC || ladoA == ladoC){
                    System.out.println("O triângulo é isósceles (dois lados iguals)");
                    sair();
                }else  if (ladoA != ladoB || ladoB != ladoC || ladoA != ladoC) {
                    System.out.println("O triângulo é escaleno (todos os lados diferentes)");
                    sair();
                }


    }

    //metodo calcular ângulos
    public static void angulos() {
        System.out.println("Calculo dos ângulos pela lei dos cossenos");
        // Cálculo dos ângulos pela Lei dos Cossenos
        double A = Math.toDegrees(Math.acos((ladoB*ladoB + ladoC*ladoC - ladoA*ladoA) / (2 * ladoB * ladoC)));
        double B = Math.toDegrees(Math.acos((ladoA*ladoA + ladoC*ladoC - ladoB*ladoB) / (2 * ladoA * ladoC)));
        double C = Math.toDegrees(Math.acos((ladoA*ladoA + ladoB*ladoB - ladoC*ladoC) / (2 * ladoA * ladoB)));

        // Imprimir os ângulos
        System.out.printf("Ângulo A = %.2f°%n", A);
        System.out.printf("Ângulo B = %.2f°%n", B);
        System.out.printf("Ângulo C = %.2f°%n", C);

        //sair
        sair();
    }

    public static void main(String[] args) {

       principal();


    }


}
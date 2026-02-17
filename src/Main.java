import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        while (true) {
            System.out.println("==== CALCULADORA DE AREAS ====");

            System.out.println("1 - Área do quadrado");
            System.out.println("2 - Área do retangulo");
            System.out.println("3 - Área do triangulo");
            System.out.println("0 - Sair");
            System.out.print("Escolha:");
            int opcao = sc.nextInt();


            if (opcao == 1) {
                double lado;
                while (true) {
                    System.out.println("Digite o lado do quadrado: ");
                    lado = sc.nextDouble();

                    if (lado > 0){
                        break;
                    } else {
                        System.out.println("O valor deve ser maior que 0");
                    }
                }
                    double area = calcularQuadrado(lado);
                    System.out.println("Área do quadrado: " + area);

            } else if (opcao == 2) {
                double lado1;
                double lado2;
                while (true) {
                    System.out.println("Digite o comprimento do retangulo: ");
                    lado1 = sc.nextDouble();
                    System.out.println("Digite a altura do retangulo: ");
                    lado2 = sc.nextDouble();

                    if (lado1 > 0 && lado2 > 0){
                        break;
                    } else {
                        System.out.println("O valor deve ser maior que 0");
                    }
                }
                double area = calcularRetangulo(lado1, lado2);
                System.out.println("Area do retangulo: " + area);

            } else if (opcao == 3) {
                double lado1;
                double lado2;
                while (true) {
                    System.out.println("Digite a base do triangulo: ");
                    lado1 = sc.nextDouble();
                    System.out.println("Digite a altura do triangulo: ");
                    lado2 = sc.nextDouble();

                    if (lado1 > 0 && lado2 > 0){
                        break;
                    } else {
                        System.out.println("O valor deve ser maior que 0");
                    }
                }
                double area = calcularTriangulo(lado1, lado2);

                System.out.println("Area do triangulo: " + area);

            } else if (opcao == 0) {
                System.out.println("Encerrando...");
                break;
            } else {
                System.out.println("Digite uma opção valida.");
            }
            while (true) {
                System.out.println("Deseja continuar? (S/N)");
                String continuar = sc.next();

                if (continuar.equalsIgnoreCase("S")) {
                    break;
                } else if (continuar.equalsIgnoreCase("N")) {
                    return;
                } else {
                    System.out.println("Digite uma opção valida!!!");
                }
            }
        }
    }
    public static double calcularQuadrado(double lado) {
        return lado * lado;
    }
    public static double calcularRetangulo(double lado1, double lado2) {
        return lado1 * lado2;
    }
    public static double calcularTriangulo(double lado1, double lado2) {
        return (lado1 * lado2) / 2;
    }
}

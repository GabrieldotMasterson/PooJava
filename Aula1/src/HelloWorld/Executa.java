package HelloWorld;

import java.util.Scanner;

public class Executa {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos objetos você quer criar?: ");
        int q = sc.nextInt();
        sc.nextLine(); 

        for (int i = 0; i < q; i++) {
            System.out.println("***".repeat(10));
            Teste obj = new Teste();

            System.out.print("Qual a cor?: ");
            String cor = sc.nextLine();

            System.out.print("Qual o ano?: ");
            int ano = sc.nextInt();
            sc.nextLine();

            System.out.print("Qual o valor?: ");
            long valor = sc.nextInt();
            sc.nextLine(); 

            obj.ano = ano;
            obj.cor = cor;
            obj.valor = valor;

            System.out.println("\n+++++".repeat(10));
            System.out.println("Objeto " + (i + 1));
            System.out.println("Ano: " + obj.ano);
            System.out.println("Cor: " + obj.cor);
            System.out.println("Valor: " + obj.valor);
            System.out.println("+++++\n".repeat(10));
        }

        sc.close(); 
    }
}

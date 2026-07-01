package Unidade3;

import java.util.Scanner;

public class Uni3Exe16 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

    // Entrada
    System.out.print("Informe o valor total da compra: ");
    int comp = teclado.nextInt();
    System.out.print("Informe o valor do pagamento: ");
    int pagam = teclado.nextInt();

    // Processo
    int troco = pagam - comp;

    int nota200 = troco / 200;
    troco %= 200;

    int nota100 = troco / 100;
    troco %= 100;

    int nota50 = troco / 50;
    troco %= 50;

    int nota20 = troco / 20;
    troco %= 20;

    int nota10 = troco / 10;
    troco %= 10;

    int nota5 = troco / 5;
    troco %= 5;

    int nota2 = troco / 2;
    troco %= 2;

    int nota1 = troco;

    int minimo = nota200 + nota100 + nota50 + nota20 + nota10 + nota5 + nota2 + nota1;

    // Saída
    System.out.println("O número de cédulas a ser devolvido é " + (minimo));
    System.out.println("O número de cédulas de 200 reais a ser devolvido é " + (nota200));
    System.out.println("O número de cédulas de 100 reais a ser devolvido é " + (nota100));
    System.out.println("O número de cédulas de 50 reais a ser devolvido é " + (nota50));
    System.out.println("O número de cédulas de 20 reais a ser devolvido é " + (nota20));
    System.out.println("O número de cédulas de 10 reais a ser devolvido é " + (nota10));
    System.out.println("O número de cédulas de 5 reais a ser devolvido é " + (nota5));
    System.out.println("O número de cédulas de 2 reais a ser devolvido é " + (nota2));
    System.out.println("O número de cédulas de 1 real a ser devolvido é " + (nota1));

    teclado.close();
  }
}

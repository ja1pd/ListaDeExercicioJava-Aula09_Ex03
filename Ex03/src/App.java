// Nome: João Pedro Bastos Neves
// Matricula: 1261948367

import java.util.Scanner;

public class App {

    public static int encontrarMaior(int[] numeros) {
        int maior = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] >= maior )  {
                maior = numeros[i];
            }
        }
        return maior;
    }

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        int tamanho;
        int num;

        System.out.print("Insira o tamanho da lista: ");
        tamanho = scanner.nextInt();
        int[] array = new int[tamanho];


        for (int i = 0; i < tamanho; i++) {
            System.out.print("Insira o "+(i+1)+"° Item da Lista:");
            num = scanner.nextInt();
            array[i] = num;
        }

        System.out.println("O maior dos valores da lista é: " + encontrarMaior(array));

        scanner.close();
    }
}

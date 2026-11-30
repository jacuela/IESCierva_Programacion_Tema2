package _7examen;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Tamaño de la matri [1..10]:");
        int tam = Integer.parseInt(teclado.nextLine());

        int[][] matriz = matriz_aleatoria(tam);
        imprimir_matriz(matriz);

    }

    public static int[][] matriz_aleatoria(int tam){
        Random random = new Random();
        final int RANGO_INFERIOR = 1;
        final int RANGO_SUPERIOR = 20;
        int num;

        //Creamos la matriz
        int[][] matriz = new int[tam][tam];

        //Comprobar que el tamaño sea correcto
        if (tam<1 || tam>10){
            System.out.println("ERROR: tamaño incorrecto");

        }else{
            //Rellenamos la matriz con aleatorios entre [1..1000]
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {

                    //Generar un numero aleatorio sin repetir
                    do {
                        num = random.nextInt(RANGO_INFERIOR, RANGO_SUPERIOR + 1);
                    }while (numRepetido(matriz, num));
                    //Si paso el while, el numero vale
                    matriz[i][j] = num;
                }
            }
        }

        return matriz;
    }

    public static  void imprimir_matriz(int[][]matriz){
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%5d",matriz[i][j]);
            }
            System.out.println();
        }
    }

    public static boolean numRepetido(int[][] matriz, int num){
        //Este metodo me dice si el numero 'num' ya esta en la matriz
        for (int i = 0; i <matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j]==num){
                    return true;
                }
            }
        }
        return false;
    }

}

package _7examen;

import utilidades.Util;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Random random = new Random();
        //Genero
        int []lista = new int[10];
        for (int i = 0; i < lista.length; i++) {
            lista[i] = random.nextInt(1,11);
        }

        //int []lista ={1,2,3,4,5,3,4,2,1};
        Util.imprimirArray(lista);

        System.out.println("Dime un numero:");
        int num = Integer.parseInt(teclado.nextLine());

        int posi = busqueda_array_unidimensional(num,lista);

        if (posi==-1){
            System.out.println("En numero no está en la lista");
        }else{
            System.out.println("El numero está en la posición "+posi);
        }

    }

    public static int busqueda_array_unidimensional(int num, int[]lista){
        for (int i = 0; i <lista.length; i++) {
            if (lista[i]==num){
                return i;
            }
        }
        return -1;

    }
}

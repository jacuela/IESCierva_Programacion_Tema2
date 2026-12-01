package _7examen;

import java.util.Random;

public class Ejercicio02 {
    public static void main(String[] args) {
        int atletas = 2;
        int lanzamientos = 2;

        competicion_atletismo(atletas,lanzamientos);



    }

    public static void competicion_atletismo(int atletas, int lanza){
        Random random = new Random();

        double[][]competicion = new double[atletas][lanza];

        for (int i = 0; i < atletas; i++) {
            for (int j = 0; j < lanza; j++) {
                competicion[i][j] = random.nextDouble(10,60);
            }
        }
        imprimir_matriz(competicion);

        //Calcular el mejor lanzamiento y numero de atleta
        //Calcular el peor lanzamiento y numero de atleta
        //Calcular la media de lanzamientos y numero de atleta

        double max = competicion[0][0];
        int atleta_max = -1;

        double min = competicion[0][0];
        int atleta_min = -1;

        double suma = 0;
        double media;

        for (int i = 0; i < atletas ; i++) {
            for (int j = 0; j < lanza; j++) {
                if (competicion[i][j]>max){
                    max = competicion[i][j];
                    atleta_max = i;

                }
                if (competicion[i][j]<min){
                    min = competicion[i][j];
                    atleta_min = i;
                }
                suma = suma + competicion[i][j];
            }
        }
        //Calculo la media de lanzamientos
        media = suma / (atletas*lanza);

        System.out.printf("Max lanzamiento: %f (atleta %d)\n",max,atleta_max);
        System.out.printf("Min lanzamiento: %f (atleta %d)\n",min,atleta_min);
        System.out.printf("Media lanzamientos: %f\n",media);






    }

    public static void imprimir_matriz(double[][]matriz){
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("| %5.2f  ",matriz[i][j]);
            }
            System.out.println();
        }
    }




}

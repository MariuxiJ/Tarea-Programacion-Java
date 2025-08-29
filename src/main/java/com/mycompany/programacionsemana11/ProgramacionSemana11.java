
package com.mycompany.programacionsemana11;


public class ProgramacionSemana11 {

 public static void main(String[] args) {
        // Matriz bidimensional de 3x3
        int[][] matriz = {
            {10, 25, 30},
            {45, 55, 60},
            {75, 80, 95}
        };

        // El valor que queremos encontrar
        int valorBuscado = 55;

        boolean encontrado = false;
        int fila = -1;
        int columna = -1;

        // Bucle para buscar el valor en la matriz
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == valorBuscado) {
                    encontrado = true;
                    fila = i;
                    columna = j;
                    break;
                }
            }
            if (encontrado) {
                break;
            }
        }

        // Mostrar el resultado una vez que la búsqueda ha terminado
        if (encontrado) {
            System.out.println("El valor " + valorBuscado + " se encontró en la posición [" + fila + "][" + columna + "].");
        } else {
            System.out.println("El valor " + valorBuscado + " no se encontró en la matriz.");
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemacalificaciones;

import java.util.Scanner;

/**
 *
 * @author USER
 */
public class SistemaCalificaciones {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese el numero de notas: ");
        int n = sc.nextInt();

        Estudiante estudiante = new Estudiante(nombre, n);

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            estudiante.setNota(i, sc.nextDouble());
        }

        IPromedio promedioService = new CalcularPromedio();
        IPenalizacion penalizacionService = new AplicarPenalizacion();
        IMostrar mostrar = new MostrarEstudiante();

        double promedio = promedioService.calcular(estudiante.getNotas());
        double promedioPenalizado = penalizacionService.aplicar(promedio);

        mostrar.mostrar(promedio, promedioPenalizado);
    }
}

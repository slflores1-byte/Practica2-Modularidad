/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestioncurso;

import java.util.Scanner;

/**
 *
 * @author USER
 */
public class GestionCurso {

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

        INotas gestor = new ModificarNotas();
        IPromedio prom = new CalcularPromedio();
        Mostrar mostrar = new MostrarDatos();

        gestor.modificar(estudiante.getNotas());
        double promedio = prom.calcular(estudiante.getNotas());

        mostrar.mostrarNotas(estudiante.getNotas());
        mostrar.mostrarPromedio(promedio);
    }
}

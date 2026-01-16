/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculoacademico;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class CalculoAcademico {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del estudiante: ");
        String nombre = sc.nextLine();

        System.out.print("Cantidad de notas: ");
        int n = sc.nextInt();

        double[] notas = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        Estudiante estudiante = new Estudiante(nombre, notas);

        CalculoPromedio calculador = new CalcularPromedio();
        BonoAcademico bono = new CalcularBono();

        CalculoEstudiante servicio = new CalculoEstudiante(calculador, bono);
        servicio.procesar(estudiante);

        ReporteEstudiante reporte = new MostrarEstudiante();
        reporte.mostrar(estudiante);

        sc.close();
    }
}

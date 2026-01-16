/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package evaluacionnotamin;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class IngresarNotas {
    Scanner sc = new Scanner(System.in);
    public int numNotas() {
        System.out.print("Ingrese el numero de notas: ");
        return sc.nextInt();
    }

    public double[] ingresarNotas(int numNotas) {
        double[] notas = new double[numNotas];

        System.out.println("Ingrese las notas:");
        for (int i = 0; i < numNotas; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        return notas;
    }
}

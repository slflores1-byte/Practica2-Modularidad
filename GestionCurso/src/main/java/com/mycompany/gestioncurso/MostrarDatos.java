/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestioncurso;

/**
 *
 * @author USER
 */
public class MostrarDatos implements Mostrar {

    @Override
    public void mostrarNotas(double[] notas) {
        System.out.println("Notas finales:");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
        }
    }

    @Override
    public void mostrarPromedio(double promedio) {
        System.out.println("Promedio final: " + promedio);
    }
}

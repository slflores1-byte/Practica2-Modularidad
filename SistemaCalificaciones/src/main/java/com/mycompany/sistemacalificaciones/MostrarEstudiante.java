/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemacalificaciones;

/**
 *
 * @author USER
 */
public class MostrarEstudiante implements IMostrar{

    @Override
    public void mostrar(double promedioO, double promedioP) {
        System.out.println("Promedio original: " + promedioO);
        System.out.println("Promedio penalizado: " + promedioP);
        System.out.println("Estado: " + (promedioP >= 14 ? "Aprobado" : "Reprobado"));
    }
}

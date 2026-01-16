/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemacalificaciones;

/**
 *
 * @author USER
 */
public class Estudiante {
    private String nombre;
    private double[] notas;

    public Estudiante(String nombre, int cantidadNotas) {
        this.nombre = nombre;
        this.notas = new double[cantidadNotas];
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNota(int i, double nota) {
        notas[i] = nota;
    }
}

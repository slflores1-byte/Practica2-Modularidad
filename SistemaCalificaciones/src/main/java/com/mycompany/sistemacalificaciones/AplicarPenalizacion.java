/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemacalificaciones;

/**
 *
 * @author USER
 */
public class AplicarPenalizacion implements IPenalizacion {
    @Override
    public double aplicar(double promedio) {
        return promedio - 1;
    }
}

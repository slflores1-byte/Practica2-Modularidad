/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestioncurso;

/**
 *
 * @author USER
 */
public class ModificarNotas implements INotas {

    @Override
    public void modificar(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < 8) {
                notas[i] = 0;
            }
        }
    }
}

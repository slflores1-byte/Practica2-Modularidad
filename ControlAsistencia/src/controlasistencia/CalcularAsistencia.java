/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlasistencia;

/**
 *
 * @author User
 */
public class CalcularAsistencia {
    public double calcularPorcentaje(int[] asistencias){
        int presente = 0;
        for(int a: asistencias){
            if (a==1) {
                presente++;
            }
        }
        return (presente*100)/asistencias.length;
    }
}

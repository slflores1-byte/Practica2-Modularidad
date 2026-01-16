/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlasistencia;

/**
 *
 * @author User
 */
public class Estudiante {
    private String nombre;
    private int[] asistencias;

    public Estudiante(String nombre, int[] asistencias) {
        this.nombre = nombre;
        this.asistencias = asistencias;
    }

    public String getNombre() {
        return nombre;
    }

    public int[] getAsistencias() {
        return asistencias;
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlasistencia;

/**
 *
 * @author User
 */
public class MostrarDatos {
    public void mostrarAsitencia(Estudiante e, double porcentaje, boolean cumple){
        System.out.println("---ASISTENCIAS ESTUDIANTE---");
        System.out.println("Nombre: "+e.getNombre());
        System.out.println("Asitencia(%): "+porcentaje);
        if (cumple) {
            System.out.println("Nota: El estudiante cumple el requisito");
        }else{
            System.out.println("Nota: El estudiante no cumple el requisito");
        }
    }
}

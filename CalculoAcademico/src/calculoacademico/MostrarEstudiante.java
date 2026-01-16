/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculoacademico;

/**
 *
 * @author User
 */
public class MostrarEstudiante implements ReporteEstudiante{

    @Override
    public void mostrar(Estudiante e) {
        System.out.println("\n--- REPORTE FINAL ---");
        System.out.println("Estudiante: " + e.getNombre());
        System.out.println("Promedio final: " + e.getPromedio());
        System.out.println("Estado: " + (e.isAprobado() ? "APROBADO" : "REPROBADO"));
    }
}

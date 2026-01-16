/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package controlasistencia;

/**
 *
 * @author User
 */
public class ControlAsistencia {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        IngresarDatos ingresar = new IngresarDatos();
        String nombre = ingresar.leerNombre();
        int[] asistencias = ingresar.leerAsitencia(5);
        Estudiante estudiante = new Estudiante(nombre,asistencias);
        CalcularAsistencia calcularA = new CalcularAsistencia();
        double porcentaje = calcularA.calcularPorcentaje(asistencias);
        VerificarAsistencia verificar = new VerificarAsistencia();
        boolean cumple = verificar.Cumple(porcentaje);
        MostrarDatos mostrar = new MostrarDatos();
        mostrar.mostrarAsitencia(estudiante, porcentaje, cumple);
    }
    
}

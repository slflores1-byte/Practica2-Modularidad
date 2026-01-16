/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ajustenotas;

/**
 *
 * @author User
 */
public class MostrarDatos implements IMostrar{
    
    @Override
    public void mostrar(Estudiante estudiante, double promedioA, double promedioD ){
        System.out.println("\nEstudiante: " + estudiante.getNombre());
        System.out.println("Promedio antes del ajuste: " + promedioA);
        System.out.println("Promedio despues del ajuste: " + promedioD);
    }
    
    @Override
    public void mostrarNotas(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
        }
    }
}

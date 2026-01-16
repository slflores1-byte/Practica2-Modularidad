/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package evaluacionnotamin;

/**
 *
 * @author User
 */
public class MostrarNotas implements IMostrarDatos{
    @Override
    public void mostrar(double promedio, boolean cumple){
        System.out.println("Promedio final: "+promedio);
    }
    @Override
    public void mostrarNotas(double[] notas) {
        System.out.println("Notas finales:");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
        }
    }
}

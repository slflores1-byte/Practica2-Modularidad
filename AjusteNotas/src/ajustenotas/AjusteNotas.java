/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ajustenotas;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class AjusteNotas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la cantidad de notas: ");
        int n = sc.nextInt();

        double[] notas = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }
         MostrarDatos mostrar = new MostrarDatos();
        Estudiante estudiante = new Estudiante(nombre, notas);
        IPromedio calculadora = new CalcularPromedio();
        double promedioAntes = calculadora.calcularPromedio(estudiante.getNotas());
        System.out.println("Notas iniciales: ");
        mostrar.mostrarNotas(notas);
        
        AjustarNotas ajuste = new AjustarNotas();
        ajuste.aplicarBono(estudiante.getNotas());
        double promedioDespues = calculadora.calcularPromedio(estudiante.getNotas());
        
        System.out.println("Notas finales: ");
        mostrar.mostrarNotas(notas);
        mostrar.mostrar(estudiante, promedioAntes, promedioDespues);
        
    }
    
}

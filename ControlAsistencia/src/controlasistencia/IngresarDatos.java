/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlasistencia;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class IngresarDatos {
    private Scanner sc = new Scanner(System.in);
    public String leerNombre(){
        System.out.print("Ingrese el nombre del Estudiante: ");
        return sc.nextLine();
    }
    public int [] leerAsitencia(int dias){
        int [] asistencias = new int[dias];
        System.out.println("Ingrese asistencias (1= asistio ; 0= falto)");
        for (int i = 0; i < dias; i++) {
            System.out.print(" Asitencia "+(i+1)+": ");
            asistencias[i]=sc.nextInt();
        }
        return asistencias;
    }
}

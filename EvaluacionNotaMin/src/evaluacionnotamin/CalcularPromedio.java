/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package evaluacionnotamin;

/**
 *
 * @author User
 */
public class CalcularPromedio implements ICalculoPromedio {
    @Override
    public double calcular(double[] notas) {
        double suma = 0;

        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }
}

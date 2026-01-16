/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculoacademico;

/**
 *
 * @author User
 */
public class CalcularBono implements BonoAcademico {
    @Override
    public double aplicarBono(double promedio) {
        return promedio + 1;
    }
}

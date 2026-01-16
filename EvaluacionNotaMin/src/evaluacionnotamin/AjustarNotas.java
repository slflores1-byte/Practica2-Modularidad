/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package evaluacionnotamin;

/**
 *
 * @author User
 */
public class AjustarNotas implements IAjusteNotas{
    @Override
    public void ajustarNotas(double[]notas){
        for (int i = 0; i < notas.length; i++) {
            if (notas[i]<10) {
                notas[i]=10;
            }
        }
    }
}

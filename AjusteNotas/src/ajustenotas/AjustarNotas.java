/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ajustenotas;

/**
 *
 * @author User
 */
public class AjustarNotas implements IBono{
    @Override
    public void aplicarBono(double[] notas) {
        double bono=0.5;
        for (int i = 0; i < notas.length; i++) {
            notas[i] = notas[i] + bono;
        }
    }
    
    
}

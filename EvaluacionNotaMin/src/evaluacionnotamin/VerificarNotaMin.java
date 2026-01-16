/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package evaluacionnotamin;

/**
 *
 * @author User
 */
public class VerificarNotaMin implements IVerificacionNotas {
    
    @Override
    public boolean cumple(double prom){
       return prom >=10; 
    }
}

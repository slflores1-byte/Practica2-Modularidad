/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculoacademico;

/**
 *
 * @author User
 */
public class CalculoEstudiante {
    private CalculoPromedio calculo;
    private BonoAcademico bono;

    public CalculoEstudiante(CalculoPromedio calculo, BonoAcademico bono) {
        this.calculo = calculo;
        this.bono = bono;
    }

    public void procesar(Estudiante e) {
        double promedio = calculo.calcularPromedio(e.getNotas());
        promedio = bono.aplicarBono(promedio);

        e.setPromedio(promedio);
        e.setAprobado(promedio >= 14);
    }
}

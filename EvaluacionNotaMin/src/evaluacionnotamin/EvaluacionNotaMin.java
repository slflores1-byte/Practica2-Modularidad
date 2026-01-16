/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package evaluacionnotamin;

/**
 *
 * @author User
 */
public class EvaluacionNotaMin {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        IngresarNotas entrada = new IngresarNotas();
        int cantidad = entrada.numNotas();
        double[] notas = entrada.ingresarNotas(cantidad);

        Notas evaluacion = new Notas(notas);
        CalcularPromedio calculadora = new CalcularPromedio();
        AjustarNotas ajustador = new AjustarNotas();
        VerificarNotaMin verificador = new VerificarNotaMin();
        MostrarNotas reporte = new MostrarNotas();
        
        double promedioInicial = calculadora.calcular(evaluacion.getNotas());
        ajustador.ajustarNotas(evaluacion.getNotas());
        double promedioFinal = calculadora.calcular(evaluacion.getNotas());
        boolean cumple = verificador.cumple(promedioFinal);
        reporte.mostrarNotas(notas);
        reporte.mostrar(promedioFinal, cumple);
        
        
    }
    
}

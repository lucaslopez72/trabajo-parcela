import java.io.Serializable;

/**
 * Clase que representa un cuadrado medible.
 * Implementa la interfaz Poligono para calcular su área y perímetro.
 * También implementa Serializable para permitir que sus objetos puedan guardarse.
 */
public class Cuadrado implements Poligono, Serializable {

    /**
     * Medida del lado del cuadrado.
     */
    private double lado;

    /**
     * Constructor de la clase Cuadrado.
     *
     * @param lado medida del lado del cuadrado
     */
    public Cuadrado(double lado) {
        this.lado = lado;
    }

    /**
     * Calcula el área del cuadrado.
     * El área se obtiene multiplicando el lado por sí mismo.
     *
     * @return área del cuadrado
     */
    @Override
    public double calcularArea() {
        return lado * lado;
    }

    /**
     * Calcula el perímetro del cuadrado.
     * El perímetro se obtiene multiplicando el lado por cuatro.
     *
     * @return perímetro del cuadrado
     */
    @Override
    public double calcularPerimetro() {
        return lado * 4;
    }
}
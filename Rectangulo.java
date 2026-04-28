import java.io.Serializable;

/**
 * Clase que representa un rectángulo medible.
 * Implementa la interfaz Poligono para calcular su área y perímetro.
 * También implementa Serializable para permitir que sus objetos puedan guardarse.
 */
public class Rectangulo implements Poligono, Serializable {

    /**
     * Base del rectángulo.
     */
    private double base;

    /**
     * Altura del rectángulo.
     */
    private double altura;

    /**
     * Constructor de la clase Rectangulo.
     *
     * @param base   medida de la base del rectángulo
     * @param altura medida de la altura del rectángulo
     */
    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    /**
     * Calcula el área del rectángulo.
     * El área se obtiene multiplicando la base por la altura.
     *
     * @return área del rectángulo
     */
    @Override
    public double calcularArea() {
        return base * altura;
    }

    /**
     * Calcula el perímetro del rectángulo.
     * El perímetro se obtiene sumando dos veces la base y dos veces la altura.
     *
     * @return perímetro del rectángulo
     */
    @Override
    public double calcularPerimetro() {
        return (base * 2) + (altura * 2);
    }
}
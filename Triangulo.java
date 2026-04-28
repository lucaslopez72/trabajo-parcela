import java.io.Serializable;

/**
 * Clase que representa un triángulo medible.
 * Implementa la interfaz Poligono para calcular su área y perímetro.
 * También implementa Serializable para permitir que sus objetos puedan guardarse.
 */
public class Triangulo implements Poligono, Serializable {

    /**
     * Primer lado del triángulo.
     */
    private double lado1;

    /**
     * Segundo lado del triángulo.
     */
    private double lado2;

    /**
     * Tercer lado del triángulo.
     */
    private double lado3;

    /**
     * Base del triángulo.
     */
    private double base;

    /**
     * Altura del triángulo.
     */
    private double altura;

    /**
     * Constructor de la clase Triangulo.
     *
     * @param lado1  primer lado del triángulo
     * @param altura altura del triángulo
     * @param lado2  segundo lado del triángulo
     * @param lado3  tercer lado del triángulo
     * @param base   base del triángulo
     */
    public Triangulo(double lado1, double altura, double lado2, double lado3, double base) {
        this.lado1 = lado1;
        this.altura = altura;
        this.base = base;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    /**
     * Calcula el área del triángulo.
     * El área se obtiene multiplicando la base por la altura y dividiendo entre dos.
     *
     * @return área del triángulo
     */
    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    /**
     * Calcula el perímetro del triángulo.
     * El perímetro se obtiene sumando sus tres lados.
     *
     * @return perímetro del triángulo
     */
    @Override
    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }
}
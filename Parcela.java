import java.io.Serializable;
import java.util.ArrayList;
/**
 * Clase que representa una parcela formada por varias figuras geométricas
 * Cada parcela tiene un identificador y una colección de poligonos
 * donde se calcula el area y el perímetro.
 */

public class Parcela implements Serializable {
    /**
     * Identificador de la parcela
     */
    private String identificador;
    /**
     *Lista de diferentes figuras que componen la parcela
     (cuadrado,rectangulo,triangulo y circulo)
     */
    private ArrayList<Poligono> figuras;
   /**
    * Constructor de la clase parcela
    * @param identificador de la parcela
    */
    public Parcela(String identificador) {
        this.identificador = identificador;
        this.figuras = new ArrayList<>();
    }
    /**
     * Añade las figuras a la parcela
     * @param figura poligono que se une a la parcela
     */
    public void anadirFigura(Poligono figura) {
        figuras.add(figura);
    }
/**
 * Calcula el área total de la parcela sumando el área
 * de todas las figuras de la parcela
 * @return área total de la parcela
*/
    public double getAreaTotal() {
        double total = 0;
        for (Poligono figura : figuras) {
            total = total + figura.getArea();
        }
        return total;
    }
/**
 * Calcula el perímetro total de la parcela sumando el perímetro
 * de todas las figuras de la parcela
 * @return perímetro total de la parcela
 */
    public double getPerimetroTotal() {
        double total = 0;
        for (Poligono figura : figuras) {
            total = total + figura.getPerimetro();
        }
        return total;
    }
/**
 * Muestra el resumen de la parcela incluyendo sus figuras
 * el área total y el perímetro total.
 */
    public void mostrarResumen() {
        System.out.println(identificador);
        for (Poligono figura : figuras) {
            System.out.println("- " + figura);
        }
        System.out.println("Area total: " + getAreaTotal());
        System.out.println("Perimetro total: " + getPerimetroTotal());
    }
    /**
     * Devuelve una representación de la parcela
     * @return identificador de la parcela
     */
    @Override
    public String toString() {
        return identificador;
    }
}
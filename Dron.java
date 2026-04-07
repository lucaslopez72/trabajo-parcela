import java.io.Serializable;
import java.util.ArrayList;
/**
 * Clase que hace que el dron se encargue de medir parcelas
 * El dron almacena las parcelas que se van usando
 */

public class Dron implements Serializable {
    /**
     * Identificador único del dron
     */
    private String identificador;
    /**
     * Lista de parcelas medidas por el dron
     */
    private ArrayList<Parcela> parcelasMedidas;
    /**
     * Constructor de la clase Dron
     * @param identificador
     */

    public Dron(String identificador) {
        this.identificador = identificador;
        this.parcelasMedidas = new ArrayList<>();
    }
    /**
     * Añade una parcela a la lista de parcelas.
     * @param parcelaparcela que ha sido medida por el dron
     */
    public void medirParcela(Parcela parcela) {
        parcelasMedidas.add(parcela);
    }
    /**
     * Añade varias parcelas que han sido medidas por el dron
     * @param parcelas
     */
    public void medirVariasParcelas(ArrayList<Parcela> parcelas) {
        for (Parcela parcela : parcelas) {
            parcelasMedidas.add(parcela);
        }
    }
    /**
     * Muestra por pantalla el informe final mostrando el identificador del dron
     * y un resumen de todas las parcelas medidas
     */
    public void mostrarInformeFinal() {
        System.out.println("DRON: " + identificador);

        for (Parcela parcela : parcelasMedidas) {
            parcela.mostrarResumen();
            System.out.println();
        }
    }
    /**
     * Devuelve una representación del dron
     * @return cadena con el identificador del dron
     */


    @Override
    public String toString() {
        return "Dron -> identificador: " + identificador;
    }
}
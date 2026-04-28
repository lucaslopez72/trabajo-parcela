import java.io.Serializable;
/**
 * Representa un circulo medible
 * usamos este objeto para las zonas de terreno que tienen algun radio
 * 
 */

public class Circulo implements Poligono,Serializable {

    private double radio;
    public Circulo(double radio){
    this.radio=radio;
    }
    @Override
    public double calcularArea(){
        return Math.PI * (radio*radio);
    }
    @Override
    public double calcularPerimetro(){
        return 2*Math.PI * radio;
    }
    
}
 
    
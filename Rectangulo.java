import java.io.Serializable;

public class Rectangulo implements Poligono,Serializable {
    private double base,altura;
    public Rectangulo(double base,double altura){
    this.base=base;
    this.altura=altura;
    }
    @Override
    public double getArea(){
        return base * altura;
    }
    @Override
    public double getPerimetro(){
        return (base *2) + (altura*2);
    }
    
}

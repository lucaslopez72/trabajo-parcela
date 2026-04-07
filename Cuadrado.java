import java.io.Serializable;

public class Cuadrado implements Poligono,Serializable {
    private double lado;
    public Cuadrado(double lado){
    this.lado=lado;
    
    }
    @Override
    public double getArea(){
        return lado*lado;
    }
    @Override
    public double getPerimetro(){
        return (lado *4);
    }
    
    }
    

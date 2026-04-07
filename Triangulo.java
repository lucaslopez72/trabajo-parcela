import java.io.Serializable;

public class Triangulo implements Poligono,Serializable {
    private double lado1,lado2,lado3,base,altura;
    public Triangulo(double lado1,double altura,double lado2,double lado3,double base){
    this.lado1=lado1;
    this.altura=altura;
    this.base=base;
    this.lado2=lado2;
    this.lado3=lado3;
    }
    @Override
    public double getArea(){
        return (base * altura)/2;
    }
    @Override
    public double getPerimetro(){
        return (lado1 +lado2 + lado3) ;
    }
    
}

    


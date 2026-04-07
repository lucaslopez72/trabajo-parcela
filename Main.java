public class Main {

    /**
     * Crea distintas figuras geométricas,las agrupa en parcelas 
     * y utiliza un dron para medirlas y mostrar un informe final
     */
    public static void main(String[] args) {
        /**
         * Inicia el programa
         * Creo las 4 distintas figuras geométricas
         * Se crean dos parcelas y se van añadiendo figuras a cada una 
         * Se crea un dron que mide las parcelas
         * Por último muestra el informe final
         */

        Cuadrado c1 = new Cuadrado(5);
        Rectangulo r1 = new Rectangulo(4, 6);
        Circulo c2 = new Circulo(3);
        Triangulo t1 = new Triangulo(4, 5, 5, 6, 4);

        Parcela p1 = new Parcela("Parcela 1");
        p1.anadirFigura(c1);
        p1.anadirFigura(r1);

        Parcela p2 = new Parcela("Parcela 2");
        p2.anadirFigura(c2);
        p2.anadirFigura(t1);

        Dron d1 = new Dron("DR-01");

        d1.medirParcela(p1);
        d1.medirParcela(p2);

        d1.mostrarInformeFinal();
    }
}
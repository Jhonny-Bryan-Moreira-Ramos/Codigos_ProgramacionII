public class Cuadrado extends Cuadrilátero {
    public Cuadrado(String figura, double longitudLado) {
        super(figura, longitudLado,longitudLado);
    }
    @Override
    public String toString() {
        return "El " + super.figura + " tiene un perimetro de " + super.perimetro + "cm y un area de " + super.area+ " cm";
    }
}

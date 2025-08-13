public class Rectangulo extends Cuadrilátero {
    public Rectangulo(String figura, double LadoMayor, double LadoMenor) {
        super(figura, LadoMayor,LadoMenor);
    }
    @Override
    public String toString() {
        return "El " + super.figura + " tiene un perimetro de " + super.perimetro + "cm y un area de " + super.area+ " cm";
    }
}


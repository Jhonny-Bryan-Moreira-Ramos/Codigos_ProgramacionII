import java.text.DecimalFormat;
public class Circulo extends Circunferencia{
    private double radioCirculo;

    public Circulo(String figura, double radioCirculo) {
        super( figura, radioCirculo);
        this.radioCirculo = radioCirculo;
    }
    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#.##");
        return "El " + super.figura + " de radio "+ radioCirculo +" tiene un perímetro de " + df.format(super.perimetro) +
                " cm y un área de " + df.format(super.area)+ " cm";
    }
}

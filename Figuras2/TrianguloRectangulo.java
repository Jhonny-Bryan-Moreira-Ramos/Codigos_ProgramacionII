public class TrianguloRectangulo extends Triangulo {

    public TrianguloRectangulo(String figura, double base, double altura) {
        super(figura, base, altura);
        calcularPerimetro();
    }

    @Override
    public void calcularPerimetro() {
        double hipotenusa = (super.base*super.base)+(super.altura*super.altura);
        perimetro = super.base + super.altura + Math.sqrt(hipotenusa);
    }
    @Override
    public String toString() {
        return "El "+ super.figura + " tiene un area de: " + super.area + " cm y un perímetro de: " + super.perimetro+ " cm";
    }
}

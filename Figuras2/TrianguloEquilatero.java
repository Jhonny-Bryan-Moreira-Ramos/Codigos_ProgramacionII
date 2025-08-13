public class TrianguloEquilatero extends Triangulo {
    public TrianguloEquilatero(String figura, int base, int altura) {
        super(figura, base, altura);
        this.figura = figura;
        calcularPerimetro();
    }

    @Override
    public void calcularPerimetro() {
        perimetro = 3 * super.base;
    }

    @Override
    public String toString() {
        return "El "+ super.figura + " tiene un area de: " + super.area + "cm  y un perímetro de: " + super.perimetro + " cm";
    }
}

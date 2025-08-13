public class TrianguloIsosceles extends Triangulo {
    private final double ladoComun;
    public TrianguloIsosceles(String figura, int base, int altura, int ladoComun) {
        super(figura,base, altura);
        this.ladoComun = ladoComun;
        calcularPerimetro();
    }

    @Override
    public void calcularPerimetro() {
        perimetro = ladoComun + super.base;
    }

    @Override
    public String toString() {
        return "El "+ super.figura + " tiene un area de: " + super.area + " cm y un perímetro de: " + super.perimetro+ " cm";

    }
}

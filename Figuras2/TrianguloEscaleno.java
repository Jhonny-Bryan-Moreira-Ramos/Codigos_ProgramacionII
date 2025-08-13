
public class TrianguloEscaleno extends Triangulo {
    private  double ladoB;
    private  double ladoC;

    public TrianguloEscaleno(String figura, double base, double altura, double ladoB, double ladoC ){
        super(figura, base, altura);
        this.ladoB = ladoB;
        this.ladoC = ladoC;
        calcularPerimetro();
    }
    @Override
    public void calcularPerimetro() {
        perimetro = super.base+ ladoB + ladoC;
    }
    @Override
    public String toString() {
        return "El "+ super.figura + " tiene un perímetro de: " + super.perimetro +"cm y un area de: " + super.area+ " cm";
    }
}

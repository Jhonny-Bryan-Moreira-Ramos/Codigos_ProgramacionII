import java.util.regex.Pattern;

public class Decimal extends Número{


    public Decimal(double valor) {

        super(valor);
    }

    public Decimal(String notación) {

        super(notación);
    }

    protected void transformarADecimal() {
        if(validarNumero()){
            valor = Double.parseDouble(notación);
        }
    }

    protected void transformarANotación() {

        notación = String.valueOf(valor);
    }

    @Override
    public double obtenerDecimal() {
        if(validarNumero()== true){
            return valor;
        }
        return 0;
    }

    @Override
    public double obtenerImaginario() {
        return 0;
    }

    @Override
    public boolean validarNumero() {
        String regex = "^[-+]?\\d+(\\.\\d+)?$";

        boolean esValido = Pattern.matches(regex, notación);
        if (esValido) {
            return true;
        } else {

            return false;
        }
    }

    @Override
    public String toString() {

        return String.valueOf(valor);
    }
}

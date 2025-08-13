import java.util.regex.Pattern;

public class Binario extends Número {
    public Binario(String notación) {

        super(notación);
    }

    @Override
    protected void transformarADecimal() {
        if(validarNumero()){
            for(int i = notación.length()-1; i >= 0 ; i --){
                if(notación.charAt(i)==49){
                    valor += Math.pow(2, notación.length()-1-i);
                }

            }
        }

    }

    @Override
    protected void transformarANotación() {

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
        String regex = "^[01]+$";

        boolean esValido = Pattern.matches(regex, notación);
        if (esValido) {
            return true;
        } else {

            return false;
        }
    }

    @Override
    public String toString() {
        return super.notación;
    }
}

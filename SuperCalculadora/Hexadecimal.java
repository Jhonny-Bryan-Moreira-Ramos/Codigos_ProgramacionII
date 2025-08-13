import java.util.regex.Pattern;

public class Hexadecimal extends Número {
    public Hexadecimal(String notación) {
        super(notación);
    }

    @Override
    protected void transformarADecimal() {
        if(validarNumero()){
            for(int i = notación.length()-1; i >= 0 ; i --){
                if((notación.charAt(i) >= 48) && (notación.charAt(i) <= 57)) {
                    valor += Integer.parseInt(String.valueOf(notación.charAt(i))) * Math.pow(16, notación.length()-1-i); //empezar de forma alrevez el arreglo ejemplo: 5,4,3,2,1,0
                } else if (notación.charAt(i) == 65) {
                    valor += 10 * Math.pow(16, notación.length()-1-i);
                } else if (notación.charAt(i) == 66) {
                    valor += 11 * Math.pow(16, notación.length()-1-i);
                } else if (notación.charAt(i) == 67) {
                    valor += 12 * Math.pow(16, notación.length()-1-i);
                } else if (notación.charAt(i) == 68) {
                    valor += 13 * Math.pow(16, notación.length()-1-i);
                } else if (notación.charAt(i) == 69) {
                    valor += 14 * Math.pow(16, notación.length()-1-i);
                } else if (notación.charAt(i) == 70) {
                    valor += 15 * Math.pow(16, notación.length()-1-i);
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
        String regex = "^[0-9A-Fa-f]+$";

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

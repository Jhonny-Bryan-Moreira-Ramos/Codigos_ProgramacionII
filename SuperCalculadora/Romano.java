import java.util.regex.Pattern;

public class Romano extends Número {
    public Romano(String notación) {
        super(notación);
    }

    @Override
    protected void transformarADecimal() {
        if(validarNumero()){
            for (int i = notación.length()-1; i >=0 ; i--) {
                if(i!=0){
                    if(obtenerValorRomano(notación.charAt(i))>obtenerValorRomano(notación.charAt(i-1))){
                        valor+=obtenerValorRomano(notación.charAt(i))-obtenerValorRomano(notación.charAt(i-1));
                    }else{
                        valor+=obtenerValorRomano(notación.charAt(i))+obtenerValorRomano(notación.charAt(i-1));
                    }
                    i=i-1;
                }else{
                    valor+=obtenerValorRomano(notación.charAt(i));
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
        String regex = "^(M{0,3})(CM|CD|D?C{0,3})(XC|XL|L?X{0,3})(IX|IV|V?I{0,3})$";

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

    public int obtenerValorRomano(char letra){
        int valor = 0;

        if (letra == 73) {
            valor = 1;
        } else if (letra == 86) {
            valor = 5;
        } else if (letra == 88) {
            valor = 10;
        } else if (letra == 76) {
            valor = 50;
        } else if (letra == 67) {
            valor = 100;
        } else if (letra == 77) {
            valor = 1000;
        }
        return valor;
    }
}

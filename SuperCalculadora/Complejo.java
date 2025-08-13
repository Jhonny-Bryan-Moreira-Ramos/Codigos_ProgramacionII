import java.util.regex.Pattern;

public class Complejo extends Número{



    public Complejo(String notación) {
        super(notación);
    }
    @Override
    public boolean validarNumero(){
        String regex = "^[-+]?\\d+(\\.\\d+)?([+-](\\d+(\\.\\d+)?))?i$";
        boolean esValido = Pattern.matches(regex, notación);
        if (esValido) {
            return true;
        } else {

            return false;
        }
    }



    @Override
    protected void transformarADecimal() {

        char letra;
        if(validarNumero()){
            for (int i = 0; i < notación.length()-1 ; i++) {
                letra = notación.charAt(i);


                if((letra == 43 || letra == 45)&&(i != 0)){

                    valor = Integer.parseInt(notación.substring(0,i));

                    valorImaginario = Integer.parseInt(notación.substring(i+1,notación.length()-1));
                    if(letra ==45){
                        valorImaginario = valorImaginario * - 1;
                    }
                    break;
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

    public double obtenerImaginario(){
        return valorImaginario;
    }

    @Override
    public String toString() {
        return super.notación;
    }
}

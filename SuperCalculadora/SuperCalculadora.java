public class SuperCalculadora {
    public static Decimal sumar(Número sumando, Número sumando2) {
        if(sumando.validarNumero() && sumando2.validarNumero() ){
            Decimal resultado = new Decimal(
                    sumando.obtenerDecimal() + sumando2.obtenerDecimal());
            System.out.println("-----------------------------------------------");
            System.out.println("La suma de "+ sumando + " y " + sumando2 +" es: ");
            return resultado;
        }
        System.out.println("-----------------------------------------------");
        System.out.println("Datos incorrectos");
        System.out.println("No se puede realizar la operación ");
        return new Decimal(0);
    }

    public static Decimal restar(Número sumando, Número sumando2) {
        if(sumando.validarNumero() && sumando2.validarNumero() ){
            Decimal resultado = new Decimal(
                    sumando.obtenerDecimal() - sumando2.obtenerDecimal());
            System.out.println("-----------------------------------------------");
            System.out.println("La resta de "+ sumando + " y " + sumando2 +" es: ");
            return resultado;
        }
        System.out.println("-----------------------------------------------");
        System.out.println("Datos incorrectos");
        System.out.println("No se puede realizar la operación ");
        return new Decimal(0);
    }

    public static Decimal multiplicar(Número sumando, Número sumando2) {
        if(sumando.validarNumero() && sumando2.validarNumero() ){
            Decimal resultado = new Decimal(
                    sumando.obtenerDecimal() * sumando2.obtenerDecimal());
            System.out.println("-----------------------------------------------");
            System.out.println("La multiplicación de "+ sumando + " y " + sumando2 +" es: ");
            return resultado;
        }
        System.out.println("-----------------------------------------------");
        System.out.println("Datos incorrectos");
        System.out.println("No se puede realizar la operación ");
        return new Decimal(0);
    }

    public static Decimal dividir(Número sumando, Número sumando2) {
        if(sumando.validarNumero() && sumando2.validarNumero() ){
            if(sumando2.obtenerDecimal() == 0 ){
                Decimal resultado = null;
                System.out.println("-----------------------------------------------");
                System.out.println("No se puede realizar la división para 0");
                return resultado;

            }else {
                Decimal resultado = new Decimal(
                        sumando.obtenerDecimal() / sumando2.obtenerDecimal());
                System.out.println("-----------------------------------------------");
                System.out.println("La división de "+ sumando + " y " + sumando2 +" es: ");
                return resultado;
        }

        }
        System.out.println("-----------------------------------------------");
        System.out.println("Datos incorrectos");
        System.out.println("No se puede realizar la operación ");
        return new Decimal(0);

    }

    public static String sumarComplejo(Número sumando, Número sumando2){
            if(sumando.validarNumero() && sumando2.validarNumero() ){
                Decimal resultadoReal = new Decimal(
                        sumando.obtenerDecimal() + sumando2.obtenerDecimal());
                Decimal resultadoImaginario = new Decimal(
                        sumando.obtenerImaginario() + sumando2.obtenerImaginario());
                if(Double.parseDouble(resultadoImaginario.toString()) < 0 ){
                    System.out.println("-----------------------------------------------");
                    System.out.println("La suma de "+ sumando + " y " + sumando2 +" es: ");
                    return resultadoReal.toString() + resultadoImaginario.toString() + "i";
                }else{
                    System.out.println("-----------------------------------------------");
                    System.out.println("La suma de "+ sumando + " y " + sumando2 +" es: ");
                    return resultadoReal.toString() + "+" + resultadoImaginario.toString() + "i";
                }
            }
            System.out.println("-----------------------------------------------");
            System.out.println("Datos incorrectos");
            return "No se puede realizar la operación ";


    }

    public static String restarComplejo(Número sumando, Número sumando2){
        if(sumando.validarNumero() && sumando2.validarNumero() ){
            Decimal resultadoReal = new Decimal(
                    sumando.obtenerDecimal() + (sumando2.obtenerDecimal()*-1));
            Decimal resultadoImaginario = new Decimal(
                    sumando.obtenerImaginario() + (sumando2.obtenerImaginario()*-1));
            if(Double.parseDouble(resultadoImaginario.toString()) < 0 ){
                System.out.println("-----------------------------------------------");
                System.out.println("La resta de "+ sumando + " y " + sumando2 +" es: ");
                return resultadoReal.toString() + resultadoImaginario.toString() + "i";
            }else{
                System.out.println("-----------------------------------------------");
                System.out.println("La resta de "+ sumando + " y " + sumando2 +" es: ");
                return resultadoReal.toString() + "+" + resultadoImaginario.toString() + "i";
            }
        }
        System.out.println("-----------------------------------------------");
        System.out.println("Datos incorrectos");
        return "No se puede realizar la operación ";


    }

    public static String multiplicarComplejo(Número sumando, Número sumando2){
        if(sumando.validarNumero() && sumando2.validarNumero() ){
            Decimal valor1 = new Decimal(
                    sumando.obtenerDecimal()*(sumando2.obtenerDecimal()));
            Decimal valor2 = new Decimal(
                    (sumando.obtenerDecimal()* sumando2.obtenerImaginario()) + (sumando.obtenerImaginario()* sumando2.obtenerDecimal()));
            Decimal valor3 = new Decimal(
                    (sumando.obtenerImaginario()*(sumando2.obtenerImaginario()))*-1);
            int resultadoReal = (int)Double.parseDouble(valor1.toString()) +(int)Double.parseDouble(valor3.toString());
            int resultadoImaginario = (int)Double.parseDouble(valor2.toString());
            if(resultadoImaginario < 0 ){
                System.out.println("-----------------------------------------------");
                System.out.println("La multiplicación de "+ sumando + " y " + sumando2 +" es: ");
                return String.valueOf(resultadoReal) + String.valueOf(resultadoImaginario) + "i";
            }else{
                System.out.println("-----------------------------------------------");
                System.out.println("La multiplicación de "+ sumando + " y " + sumando2 +" es: ");
                return String.valueOf(resultadoReal) + "+" + String.valueOf(resultadoImaginario) + "i";
            }
        }
        System.out.println("-----------------------------------------------");
        System.out.println("Datos incorrectos");
        return "No se puede realizar la operación ";

    }

    public static String multiplicarComplejoParaDivision(Número sumando, Número sumando2){

        Decimal valor1 = new Decimal(
                sumando.obtenerDecimal()*(sumando2.obtenerDecimal()));
        Decimal valor2 = new Decimal(
                (sumando.obtenerDecimal()* sumando2.obtenerImaginario()) + (sumando.obtenerImaginario()* sumando2.obtenerDecimal()));
        Decimal valor3 = new Decimal(
                (sumando.obtenerImaginario()*(sumando2.obtenerImaginario()))*-1);
        int resultadoReal = (int)Double.parseDouble(valor1.toString()) +(int)Double.parseDouble(valor3.toString());
        int resultadoImaginario = (int)Double.parseDouble(valor2.toString());
        if(resultadoImaginario < 0 ){
            return String.valueOf(resultadoReal) + String.valueOf(resultadoImaginario) + "i";
        }else{
            return String.valueOf(resultadoReal) + "+" + String.valueOf(resultadoImaginario) + "i";
        }

    }

    public static String dividirComplejo(Número sumando, Número sumando2){
        if(sumando.validarNumero() && sumando2.validarNumero() ){
            String conjugadoReal = String.valueOf((int)sumando2.obtenerDecimal());
            String conjugadoImaginario = String.valueOf((int)(sumando2.obtenerImaginario()*-1));
            String conjugado = "";
            if(Double.parseDouble(conjugadoImaginario.toString()) < 0 ){
                conjugado=  conjugadoReal.toString() + conjugadoImaginario.toString() + "i";
            }else{
                conjugado= conjugadoReal.toString() + "+" + conjugadoImaginario.toString() + "i";
            }

            String numerador = multiplicarComplejoParaDivision(sumando,new Complejo(conjugado));
            Complejo numeradorFinal = new Complejo(numerador);

            double denominadorVal1 = Math.pow(sumando2.obtenerDecimal(),2);
            double denominadorVal2;
            if(sumando2.obtenerImaginario() < 0){
                denominadorVal2 = Math.pow(sumando2.obtenerImaginario(),2);
            }else{
                denominadorVal2 = Math.pow(sumando2.obtenerImaginario(),2)*-1;
            }
            double denominador = denominadorVal1 + denominadorVal2;
            Decimal resultadoReal = new Decimal(Double.parseDouble(String.valueOf((int)numeradorFinal.obtenerDecimal())) / denominador);
            Decimal resultadoImaginario = new Decimal(Double.parseDouble(String.valueOf((int)numeradorFinal.obtenerImaginario())) / denominador);

            if(Double.parseDouble(resultadoImaginario.toString()) < 0 ){
                System.out.println("-----------------------------------------------");
                System.out.println("La división de "+ sumando + " y " + sumando2 +" es: ");
                return resultadoReal.toString() + resultadoImaginario.toString() + "i";
            }else{
                System.out.println("-----------------------------------------------");
                System.out.println("La división de "+ sumando + " y " + sumando2 +" es: ");
                return resultadoReal.toString() + "+" + resultadoImaginario.toString() + "i";
            }
        }
        System.out.println("-----------------------------------------------");
        System.out.println("Datos incorrectos");
        return "No se puede realizar la operación ";

    }
}

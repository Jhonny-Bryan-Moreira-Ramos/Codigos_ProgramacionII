// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {

        SuperCalculadora calculadora = new SuperCalculadora();
        System.out.println(SuperCalculadora.sumar(new Romano("XVII"), new Romano("XIX")));

        System.out.println(SuperCalculadora.dividir(new Romano("IIII"), new Romano("III")));

        System.out.println(SuperCalculadora.multiplicar(new Binario("010011"), new Binario("0101101")));

        System.out.println(SuperCalculadora.sumar(new Decimal("12"), new Binario("10")));

        System.out.println(SuperCalculadora.sumar(new Hexadecimal("A9F123"), new Romano("XX")));

        System.out.println(SuperCalculadora.sumarComplejo(new Complejo("5-4i"), new Complejo("3-5i")));

        System.out.println(SuperCalculadora.restarComplejo(new Complejo("5-4i"), new Complejo("3-5i")));

        System.out.println(SuperCalculadora.multiplicarComplejo(new Complejo("-3-5i"), new Complejo("7+4i")));

        System.out.println(SuperCalculadora.dividirComplejo(new Complejo("-4+5i"), new Complejo("8-2i")));

        System.out.println(SuperCalculadora.sumarComplejo(new Romano("XXX"), new Complejo("3-5i")));

        System.out.println(SuperCalculadora.sumarComplejo(new Complejo("4-5i"), new Romano("C")));

        System.out.println(SuperCalculadora.dividir(new Romano("X"), new Romano("II")));






    }

}

import java.util.ArrayList;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {

        //CREAR LOS INGREDIENTES DISPONIBLES EN EL RESTAURANTE
        Ingrediente pollo = new Ingrediente("pollo",1.25);
        Ingrediente arroz = new Ingrediente("arroz",1);
        Ingrediente carne = new Ingrediente("carne",2.20);
        Ingrediente papas = new Ingrediente("papas",1);
        Ingrediente cola = new Ingrediente("cola",1.50);
        Ingrediente pescado = new Ingrediente("pescado",2.20);
        Ingrediente ensalada = new Ingrediente("ensalada",0.50);
        Ingrediente jugo = new Ingrediente("jugo",0.75);

        //CREAR EL ALMUERZO CON SUS INGREDIENTES

        ArrayList<Ingrediente> Combo1 = new ArrayList<>();
        Combo1.add(pollo);
        Combo1.add(arroz);
        Combo1.add(papas);
        Combo1.add(cola);
        Almuerzo almuerzo1 = new Almuerzo("Arroz con pollo",2.50,Combo1);

        ArrayList<Ingrediente> Combo2 = new ArrayList<>();
        Combo2.add(pescado);
        Combo2.add(arroz);
        Combo2.add(ensalada);
        Combo2.add(jugo);
        Almuerzo almuerzo2 = new Almuerzo("Arroz con pescado",3.00,Combo2);

        ArrayList<Ingrediente> Combo3 = new ArrayList<>();
        Combo3.add(carne);
        Combo3.add(arroz);
        Combo3.add(papas);
        Combo3.add(jugo);
        Almuerzo almuerzo3 = new Almuerzo("Arroz con carne",3.50,Combo3);

        //CREAR EL CLIENTE
        Cliente estudiante1 = new Cliente("Ronald Moreria","1205288523");
        Cliente estudiante2 = new Cliente("Jessica Vargas","1234678734");

        //CREAR PEDIDO
        Pedido pedido1 = estudiante1.crearPedido("Pedido arroz con pescado", estudiante1, 4,almuerzo2);
        Pedido pedido2 = estudiante2.crearPedido("Pedido arroz con pollo", estudiante2, 2,almuerzo1);
        System.out.println();

        //SE PERSONALIZA EL ALMUERZO CON INGREDIENTES EXTRAS
        estudiante1.agregarPersonalizacion(pedido1,cola, 2);
        estudiante2.agregarPersonalizacion(pedido2,carne, 1);
        System.out.println();

        //SE PIDE LA CUENTA
        pedido1.imprimirPrecio();
        pedido2.imprimirPrecio();;
        System.out.println();

        //CLIENTE PAGA
        estudiante1.pagarPedido(pedido1,20.00);
        estudiante2.pagarPedido(pedido2,8.00);


    }
}
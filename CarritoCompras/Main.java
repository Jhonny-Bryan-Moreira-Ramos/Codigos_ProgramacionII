// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        //CREAR LOS PRODUCTOS QUE TIENE LA TIENDE
//        Producto jabon = new Producto("jabon", 2.20, 20);
//        Producto arroz = new Producto("Quintal de arroz", 50, 5);
//        Producto cerverza = new Producto("cerveza", 1.20, 30);
//        Producto azucar = new Producto("Roba de azucar", 15, 10);
//        Producto leche = new Producto("1 ltl leche", 0.90, 15);
//        Producto agua = new Producto("galon de agua", 1.20, 2);
//        Producto cama = new Producto("cama de trez plazas", 500, 2);

        //CREAR EL CLIENTE
        Cliente cliente1 = new Cliente("Bryan Moreira");

        //AGREGAR AL CARRITO PRODUCTOS
        cliente1.agregarAlCarrito(new Producto("1 ltl leche", 0.90, 15),15);
        cliente1.agregarAlCarrito(new Producto("jabon", 2.20, 20),5);
        cliente1.agregarAlCarrito(new Producto("cama de tres plazas", 500, 2),1);
        cliente1.agregarAlCarrito(new Producto("galon de agua", 1.20, 2),2);
        cliente1.agregarAlCarrito(new Producto("tomate",0.30,10),4);
        System.out.println();

        //TOTAL A PAGAR POR LOS PRODUCTOS DEL CARRITO
        //cliente1.calcularTotal();


        //SACAR DEL CARRITO UN PRODUCTO
        cliente1.sacarDelCarrito(cliente1.getCarrito()[0].producto);

        //System.out.println(cliente1.contarProductosEnCarrito());
        cliente1.listarProducto();
        cliente1.vaciarCarrito();
        cliente1.listarProducto();
    }
}
public class Pedido extends ElementoRestaurante{
    protected Cliente cliente;
    protected int cantidad;
    protected Almuerzo almuerzo;



    public Pedido(String nombre, Cliente cliente, int cantidad, Almuerzo almuerzo) {
        super(nombre, almuerzo.precio);//LOS PEDIDOS ORIGINALMENTE TIENEN EL PRECIO DEL ALMUERZO
        this.cliente = cliente;
        this.cantidad = cantidad;
        this.almuerzo = almuerzo;
        calcularTotal();//ACTUALIZO EL PRECIO DEL ALMUERZO SEGUN LA CANTIDAD
    }


    @Override
    public void calcularTotal() {
        precio = cantidad* almuerzo.precio;
    }

    public void imprimirPrecio(){
        System.out.println("El precio del pedido "+nombre+" del cliente "+cliente.nombre+" es de: "+precio+" por la cantidad de "+cantidad+" almuerzos incluyendo las personalizaciones");
    }
}

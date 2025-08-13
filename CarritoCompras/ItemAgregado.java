public class ItemAgregado extends Tienda{

    protected Producto producto;
    protected int cantidad;


    public ItemAgregado(Producto producto, int cantidad) {
        super(0);
        this.producto = producto;
        this.cantidad = cantidad;
        calcularTotal();
    }

    @Override
    public void calcularTotal() {
        precioTotal = producto.precio*cantidad;
    }


}

import java.sql.SQLOutput;

public class Cliente {
    protected String nombre;
    protected String cedula;

    public Cliente(String nombre, String cedula) {
        this.nombre = nombre;
        this.cedula = cedula;
    }

    public Pedido crearPedido(String nombre, Cliente cliente, int cantidad, Almuerzo almuerzo){
        Pedido nuevoPedido = new Pedido(nombre, cliente, cantidad, almuerzo);
        System.out.println("El "+nombre+" ha creado el pedido con éxito");
        return nuevoPedido;
    }

    public void agregarPersonalizacion(Pedido pedido, Ingrediente nuevoIngrediente, int cantidad){
        pedido.precio =  pedido.precio + (nuevoIngrediente.precio * cantidad);
        System.out.println("Se ha agregado "+cantidad+" "+nuevoIngrediente.nombre+" al pedido. Recuerde que tiene un valor adicional");

    }

    public void pagarPedido(Pedido pedido, double valor){
        if(pedido.precio>valor){
            System.out.println("Valor insuficiente para pagar el pedido");
        }else{
            double cambio = valor - pedido.precio;
            System.out.println("Se ha realizado el pago con éxito. Su cambio es de: "+cambio);
        }
    }


}

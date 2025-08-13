public class Cliente extends Tienda {
    protected static String nombre;
    protected static double descuento = 0;//AL PRINCIPIO EL CLIENTE NO TIENE DESCUENTOS

    public static ItemAgregado[] getCarrito() {
        return carrito;
    }

    public static void setCarrito(ItemAgregado[] carrito) {
        Cliente.carrito = carrito;
    }

    protected static ItemAgregado[] carrito = new ItemAgregado[10]; //SOLO SE PUEDE AGREGAR UN MAXIMO DE 10 PRODUCTOS AL CARRITO
    private boolean controlImpresion;


    public Cliente(String nombre) {
        super(0);
        this.nombre = nombre;
        this.descuento = descuento;
    }

    @Override
    public void calcularTotal() {
        precioTotal = 0;
        for (int i = 0; i < carrito.length; i++) {
            if(carrito[i] != null){
                precioTotal = carrito[i].precioTotal + precioTotal;
            }
        }
        System.out.println("El total a pagar por todos los productos del carrito sin el descuento es de: $" + precioTotal);

        if(calcularDescuento()){
            ItemAgregado productoBarato = carrito[0];
            for (int i = 0; i <  carrito.length; i++) {
                if(carrito[i] != null){
                    productoBarato = carrito[i];
                    break;
                }
            }

            double valorDescuento = productoBarato.precioTotal - ((productoBarato.producto.precio * descuento)*productoBarato.cantidad);
            precioTotal = precioTotal - valorDescuento;

        }

        System.out.println("El total a pagar por todos los productos del carrito es de: $"+precioTotal);

    }

    public boolean calcularDescuento(){
        if(contarProductosEnCarrito()>3 && precioTotal >150){
            System.out.println("Aplica descuento este cliente");
            descuento = 0.50;
            return true;
        }
        System.out.println("Cliente no aplica descuento");
        return false;
    }

    public int contarProductosEnCarrito(){
        int productosAgregados = 0;
        for (int i = 0; i < carrito.length; i++) {
            if(carrito[i]!=null){
                productosAgregados = productosAgregados+1;
            }
        }
        return productosAgregados;
    }

    public void agregarAlCarrito(Producto nuevoProducto, int cantidad){
        boolean carritoLleno = true;
        controlImpresion = true;
        if(nuevoProducto.stock>= cantidad){//VERIFICAR SI HAY STOCK
            ItemAgregado nuevoProductoAgregado = new ItemAgregado(nuevoProducto, cantidad);
                for (int i = 0; i < carrito.length; i++) {
                    if(carrito[i]==null){
                        carrito[i] = nuevoProductoAgregado;
                        nuevoProducto.stock = nuevoProducto.stock - cantidad;//DISMINUIR STOCK DEL PRODUCTO
                        System.out.println("Producto "+nuevoProducto.nombre+" agregado al carrito por un valor de $"+nuevoProductoAgregado.precioTotal);
                        carritoLleno = false;
                        break;
                    }
                }
                if(carritoLleno == true){
                    System.out.println("El carrito de compras está lleno");
                }

        }else{
            System.out.println("No hay stock suficiente del producto "+ nuevoProducto.nombre);
        }
    }

    public void sacarDelCarrito(Producto produtoACancelar){
        boolean productoEncontrado = false;
        if(produtoACancelar == null){
            System.out.println("No existe ningún producto en esa posición");
        }else{
            for (int i = 0; i < carrito.length; i++) {//VERIFICAR QUE EL PROUCTO SE ENCUENTRE EN EL PRODUCTO
                if(carrito[i].producto == produtoACancelar){
                    produtoACancelar.stock = produtoACancelar.stock + carrito[i].cantidad;//AUMENTAR STOCK DEL PRODUCTO
                    carrito[i]=null;
                    productoEncontrado = true;
                    System.out.println("El producto "+produtoACancelar.nombre+" se ha sacado del carrito");
                    break;
                }
            }
            if (productoEncontrado == false){
                System.out.println("Producto no encontrado en el carrito");
            }
        }

    }

    public void vaciarCarrito(){


            for (int i = 0; i < carrito.length; i++) {//VERIFICAR QUE EL PROUCTO SE ENCUENTRE EN EL PRODUCTO
                if(carrito[i] != null){
                    carrito[i].producto.stock = carrito[i].producto.stock + carrito[i].cantidad;//AUMENTAR STOCK DEL PRODUCTO
                    carrito[i]=null;
                }

            }
            System.out.println("Se vacio el carrito");
            controlImpresion = false;


    }

    public void listarProducto(){

            if(controlImpresion == true){
                System.out.println("=================================== Productos en el carrito de: "+ Cliente.nombre+" ===================================");
                for (int i = 0; i < carrito.length; i++) {
                    if(carrito[i]!=null){
                        System.out.println("Producto " + carrito[i].producto.nombre + " con un precio de: " +"$" + carrito[i].producto.precio );
                    }

                }
                calcularTotal();
            }else{
                System.out.println("No hay productos en el carrito");
            }

    }
}

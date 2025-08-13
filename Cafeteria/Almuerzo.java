import java.util.ArrayList;

public class Almuerzo extends ElementoRestaurante{

    protected ArrayList<Ingrediente> ingredientes = new ArrayList<>();

    public Almuerzo(String nombre, double precio, ArrayList<Ingrediente> ingredientes) {
        super(nombre, precio);
        this.ingredientes = ingredientes;
    }

    @Override
    public void calcularTotal() {

    }
}

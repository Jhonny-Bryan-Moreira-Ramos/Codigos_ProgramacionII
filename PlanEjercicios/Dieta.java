public class Dieta {
    private String descripción;
    public Dieta(String descripción) {
        this.descripción = descripción;
    }

    @Override
    public String toString() {
        return descripción;
    }
}

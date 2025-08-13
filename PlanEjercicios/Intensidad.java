public enum Intensidad {
    BAJA(1),
    MEDIA(1.4),
    ALTA(1.8);

    private final double porcentajeExtra;

    Intensidad(double porcentajeExtra) {
        this.porcentajeExtra = porcentajeExtra;
    }

    public double getPorcentajeExtra() {
        return porcentajeExtra;
    }
}

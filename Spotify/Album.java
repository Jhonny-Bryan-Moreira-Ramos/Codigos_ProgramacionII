public class Album extends ElementoSpotify {
    protected String foto;
    protected int anio;

    public Album(String titulo, boolean favorito, String foto, int anio) {
        super(titulo, favorito);
        this.foto = foto;
        this.anio = anio;
    }
    @Override
    public void agregarFavoritos() {
        favorito = true;
        System.out.println("Se ha agregado este elemento a favoritos");
    }

    @Override
    public String toString() {
        return "Album{" +
                "foto='" + foto + '\'' +
                ", año=" + anio +
                '}';
    }
}

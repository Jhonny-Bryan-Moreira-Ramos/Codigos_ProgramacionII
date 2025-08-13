public class Cancion extends ElementoSpotify{
    protected int duracion;
    protected int reproducciones;
    protected Album album;

    public Cancion(String titulo, boolean favorito, int duracion, int reproducciones, Album album) {
        super(titulo, favorito);
        this.duracion = duracion;
        this.reproducciones = reproducciones;
        this.album = album;
    }

    @Override
    public void agregarFavoritos() {
        favorito= true;
        System.out.println("Se ha agregado este elemento a favoritos");
    }
}

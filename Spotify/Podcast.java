public class Podcast extends ElementoSpotify{
    protected int duracion;
    protected int reproducciones;

    public Podcast(String titulo, boolean favorito, int duracion, int reproducciones) {
        super(titulo, favorito);
        this.duracion = duracion;
        this.reproducciones = reproducciones;
    }

    @Override
    public void agregarFavoritos() {
        favorito = true;
        System.out.println("Se ha agregado este elemento a favoritos");
    }
}

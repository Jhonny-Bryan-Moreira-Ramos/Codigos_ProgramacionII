public abstract class ElementoSpotify {
    protected String titulo;
    protected boolean favorito = false;

    public ElementoSpotify(String titulo, boolean favorito) {
        this.titulo = titulo;
        this.favorito = favorito;
    }

    public abstract void agregarFavoritos();
}

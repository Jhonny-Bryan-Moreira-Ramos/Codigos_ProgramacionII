import java.util.ArrayList;

public class Artista extends ElementoSpotify{
    protected String foto;
    protected String biografia;
    protected ArrayList<Album> albunes = new ArrayList<>();

    public Artista(String titulo, boolean favorito, String foto, String biografia, ArrayList<Album> albunes) {
        super(titulo, favorito);
        this.foto = foto;
        this.biografia = biografia;
        this.albunes = albunes;
    }

    @Override
    public void agregarFavoritos() {
        favorito = true;
        System.out.println("Se ha agregado este elemento a favoritos");
    }

    public void agregarAlbum(Album nuevoAlbum){
        albunes.add(nuevoAlbum);
        System.out.println("Se ha agregado el nuevo álbum con éxito");
    }
}

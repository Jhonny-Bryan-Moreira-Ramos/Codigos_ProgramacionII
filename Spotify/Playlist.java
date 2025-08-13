import java.util.ArrayList;

public class Playlist {
    protected String titulo;
    protected int duracion;
    protected ArrayList<Cancion> canciones = new ArrayList<>();
    protected Usuario usuario;

    public Playlist(String titulo, int duracion, ArrayList<Cancion> canciones, Usuario usuario) {
        this.titulo = titulo;
        this.duracion = duracion;
        this.canciones = canciones;
        this.usuario = usuario;
    }
}

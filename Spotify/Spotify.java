import java.util.ArrayList;

public class Spotify {
    protected static ArrayList<Cancion> listaCanciones = new ArrayList<>();
    protected static ArrayList<Podcast> listaPodcasts = new ArrayList<>();
    protected static ArrayList<Artista> listaArtistas = new ArrayList<>();
    protected static ArrayList<Album> listaAlbunes = new ArrayList<>();
    protected static ArrayList<Usuario> listaUsuarios = new ArrayList<>();
    protected static ArrayList<Playlist> listaPlaylists = new ArrayList<>();

    public static Artista crearArtista(String titulo, boolean favorito, String foto, String biografia, ArrayList<Album> albunes){
        Artista nuevaArtista = new Artista(titulo,favorito, foto, biografia, albunes);
        listaArtistas.add(nuevaArtista);
        return nuevaArtista;
    }

    public static Album crearAlbum(String titulo, boolean favorito, String foto, int anio){
        Album nuevaAlbum = new Album(titulo,favorito, foto, anio);
        listaAlbunes.add(nuevaAlbum);
        return nuevaAlbum;
    }

    public static Cancion crearCancion(String titulo, boolean favorito, int duracion, int reproducciones, Album album){
        Cancion nuevaCancion = new Cancion(titulo,favorito, duracion, reproducciones, album);
        listaCanciones.add(nuevaCancion);
        return nuevaCancion;
    }

    public static Usuario crearUsuario(String nombre, String usuario, String contrasenia, String email, Spotify repertorio){
        Usuario nuevoUsuario = new Usuario(nombre,usuario,contrasenia,email,repertorio);
        listaUsuarios.add(nuevoUsuario);
        return nuevoUsuario;
    }

}

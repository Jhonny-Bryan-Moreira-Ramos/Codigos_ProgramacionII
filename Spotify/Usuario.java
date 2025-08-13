import java.util.ArrayList;

public class Usuario {
    protected String nombre;
    protected String usuario;
    protected String contrasenia;
    protected String email;
    protected ArrayList<Playlist> listaPlaylist = new ArrayList<>();
    protected ArrayList<Podcast> listaPodcast = new ArrayList<>();
    protected ArrayList<Cancion> cancionesSeleccionadas = new ArrayList<>();
    protected Spotify repertorio;

    public Usuario(String nombre, String usuario, String contrasenia, String email, Spotify repertorio) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.contrasenia = contrasenia;
        this.email = email;
        this.repertorio = repertorio;
    }

    public void listarPlayListsCreados(){
        System.out.println();
        System.out.println("LISTA DE PLAYLIST QUE TIENE EL USUARIO");
        for (int i = 0; i < listaPlaylist.size(); i++) {
            System.out.println("Título: "+listaPlaylist.get(i).titulo+" Duración: "+listaPlaylist.get(i).duracion+" min");
        }
    }

    public void crearPlayList(String titulo, int duracion, ArrayList<Cancion> canciones, Usuario usuario){
        Playlist nuevoPlayList = new Playlist(titulo,duracion,canciones,usuario);
        listaPlaylist.add(nuevoPlayList);
        repertorio.listaPlaylists.add(nuevoPlayList);
        cancionesSeleccionadas.clear();
        System.out.println("Playlist creado exitosamente");
    }

    public void listarPodcastCreados(){
        System.out.println();
        System.out.println("LISTA DE PODCAST QUE TIENE EL USUARIO");
        for (int i = 0; i < listaPodcast.size(); i++) {
            System.out.println("Título: "+listaPodcast.get(i).titulo+" Duración: "+listaPodcast.get(i).duracion+" min"+" Reproducciones: "+listaPodcast.get(i).reproducciones);
        }
    }
    public Podcast crearPodcast(String titulo, boolean favorito, int duracion, int reproducciones){
        Podcast nuevaPodcast = new Podcast(titulo,favorito, duracion, reproducciones);
        repertorio.listaPodcasts.add(nuevaPodcast);
        listaPodcast.add(nuevaPodcast);
        System.out.println("Podcast creado exitosamente");
        return  nuevaPodcast;
    }

    public void seleccionarCancion(Cancion cancion){
        cancionesSeleccionadas.add(cancion);
        System.out.println("Canción "+cancion.titulo+" seleccionada exitosamente");
    }

    public void listarTodasLasCanciones(){
        System.out.println();
        System.out.println("LISTA DE TODAS LAS MUSICAS");
        for (int i = 0; i < repertorio.listaCanciones.size(); i++) {
            System.out.println("Título: "+repertorio.listaCanciones.get(i).titulo+" Duración: "+repertorio.listaCanciones.get(i).duracion+" min "+" Album: "+repertorio.listaCanciones.get(i).album+" Reproducciones: "+repertorio.listaCanciones.get(i).reproducciones);
        }
    }
    public void listarTodasLasCancionesFavoritas(){
        System.out.println();
        System.out.println("LISTA DE TODAS LAS MUSICAS FAVORITAS");
        for (int i = 0; i < repertorio.listaCanciones.size(); i++) {
            if(repertorio.listaCanciones.get(i).favorito == true){
                System.out.println("Título: "+repertorio.listaCanciones.get(i).titulo+" Duración: "+repertorio.listaCanciones.get(i).duracion+" min "+" Album: "+repertorio.listaCanciones.get(i).album+" Reproducciones: "+repertorio.listaCanciones.get(i).reproducciones);
            }

        }
    }

    public void listarTodosLosPodcast(){
        System.out.println();
        System.out.println("LISTA DE TODAS LOS PODCAST");
        for (int i = 0; i < repertorio.listaPodcasts.size(); i++) {
            System.out.println("Título: "+repertorio.listaPodcasts.get(i).titulo+" Duración: "+repertorio.listaPodcasts.get(i).duracion+" min "+" Reproducciones: "+repertorio.listaPodcasts.get(i).reproducciones);
        }
    }
    public void listarTodasLosPodcastFavoritos(){
        System.out.println();
        System.out.println("LISTA DE TODOS LOS PODCAST FAVORITOS");
        for (int i = 0; i < repertorio.listaPodcasts.size(); i++) {
            if(repertorio.listaPodcasts.get(i).favorito == true){
                System.out.println("Título: "+repertorio.listaPodcasts.get(i).titulo+" Duración: "+repertorio.listaPodcasts.get(i).duracion+" min "+" Reproducciones: "+repertorio.listaPodcasts.get(i).reproducciones);
            }

        }
    }

    public void listarTodasLosPlayList(){
        System.out.println();
        System.out.println("LISTA DE TODOS LOS PLAYLIST");
        for (int i = 0; i < repertorio.listaPodcasts.size(); i++) {
            System.out.println("Título: "+repertorio.listaPodcasts.get(i).titulo+" Duración: "+repertorio.listaPodcasts.get(i).duracion+" min "+" Reproducciones: "+repertorio.listaPodcasts.get(i).reproducciones);
        }
    }

    public void listarTodosLosAlbunes(){
        System.out.println();
        System.out.println("LISTA DE TODAS LOS ALBUNES");
        for (int i = 0; i < repertorio.listaAlbunes.size(); i++) {
            System.out.println("Título: "+repertorio.listaAlbunes.get(i).titulo+" Foto: "+repertorio.listaAlbunes.get(i).foto+" Año: "+repertorio.listaAlbunes.get(i).anio);
        }
    }
    public void listarTodosLosAlbunesFavoritos(){
        System.out.println();
        System.out.println("LISTA DE TODOS LOS ALBUNES FAVORITOS");
        for (int i = 0; i < repertorio.listaAlbunes.size(); i++) {
            if(repertorio.listaAlbunes.get(i).favorito == true){
                System.out.println("Título: "+repertorio.listaAlbunes.get(i).titulo+" Foto: "+repertorio.listaAlbunes.get(i).foto+" Año: "+repertorio.listaAlbunes.get(i).anio);
            }

        }
    }

    public void listarTodosLosArtistas(){
        System.out.println();
        System.out.println("LISTA DE TODAS LOS ARTISTAS");
        for (int i = 0; i < repertorio.listaArtistas.size(); i++) {
            System.out.println("Título: "+repertorio.listaArtistas.get(i).titulo+" Foto: "+repertorio.listaArtistas.get(i).foto+" Biografía: "+repertorio.listaArtistas.get(i).biografia);
        }
    }
    public void listarTodosLosArtistasFavoritos(){
        System.out.println();
        System.out.println("LISTA DE TODOS LOS ARTISTAS FAVORITOS");
        for (int i = 0; i < repertorio.listaArtistas.size(); i++) {
            if(repertorio.listaArtistas.get(i).favorito == true){
                System.out.println("Título: "+repertorio.listaArtistas.get(i).titulo+" Foto: "+repertorio.listaArtistas.get(i).foto+" Biografía: "+repertorio.listaArtistas.get(i).biografia);
            }

        }
    }

}

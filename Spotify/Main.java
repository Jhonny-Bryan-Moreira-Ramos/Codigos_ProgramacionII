import java.util.ArrayList;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        //CREAR SPOTIFY
        Spotify aplicacion = new Spotify();

        //CREAR ALBUNES
        Album album1 = Spotify.crearAlbum("Donde quiero estar", false, "urlfoto1",2023);
        Album album2 = Spotify.crearAlbum("Mañana será bonito", false, "urlfoto2",2023);

        //CREAR ARTISTAS
        ArrayList<Album> albunesQuevedo = new ArrayList<>();
        albunesQuevedo.add(album1);
        Artista artista1 = Spotify.crearArtista("Quevedo", false,"urlfoto1","Quevedo nació en Madrid pero a los pocos meses su familia se mudó a Brasil, donde vivió hasta los cinco años...",albunesQuevedo);

        ArrayList<Album> albunesKarolG = new ArrayList<>();
        albunesQuevedo.add(album2);
        Artista artista2 = Spotify.crearArtista("Karol G", false,"urlfoto2","Carolina Giraldo Navarro (Medellín, Colombia; 14 de febrero de 1991), conocida artísticamente como Karol G...",albunesKarolG);

        //CREAR CANCIONES
        Cancion cancion1 = Spotify.crearCancion("Ahora que",false,3,12000000,album1);
        Cancion cancion2 = Spotify.crearCancion("Vista al mar",false,2,15004000,album1);
        Cancion cancion3 = Spotify.crearCancion("Provenza",false,4,13000500,album2);
        Cancion cancion4 = Spotify.crearCancion("Gatubela",false,3,11005400,album2);

        //CREAR CANCIONES
        Usuario usuario1 = Spotify.crearUsuario("Bryan Moreira","JhonBryKira","bryan1234","bryan@gamil.com",aplicacion);

        //AGREGAR CANCIONES A FAVORITOS
        cancion1.agregarFavoritos();

        //LISTAR TODAS LAS CANCIONES QUE TIENEN EN FAVORITOS
        usuario1.listarTodasLasCancionesFavoritas();

        //LISTAR TODAS LAS CANCIONES
        usuario1.listarTodasLasCanciones();

        //SELECCIONAR LAS CANCIONES PARA CREAR EL PLAYLIST
        usuario1.seleccionarCancion(cancion1);
        usuario1.seleccionarCancion(cancion4);

        //CREAR EL PLAYLIST
        usuario1.crearPlayList("PlayList1",150, usuario1.cancionesSeleccionadas, usuario1);

        //LISTAR TODOS LOS PLAYLIST CREADOS
        usuario1.listarPlayListsCreados();

        //CREAR PODCAST
        Podcast podcast1 = usuario1.crearPodcast("Podcast 1",false, 25,123);
        Podcast podcast2 = usuario1.crearPodcast("Podcast 2",false, 123,4564);

        //LISTAR TODOS LOS PODCAST CREADOS
        usuario1.listarPodcastCreados();

        //ASIGNAR PODCAST A FAVORITOS
        podcast1.agregarFavoritos();

        //LISTAR TODOS LOS PODCAST FAVORITOS
        usuario1.listarTodasLosPodcastFavoritos();

        //LISTAR TODOS LOS ALBUNES
        usuario1.listarTodosLosAlbunes();

        //ASIGNAR ALBUM A FAVORITOS
        album1.agregarFavoritos();

        //LISTAR TODOS LOS ALBUNES FAVORITOS
        usuario1.listarTodosLosAlbunesFavoritos();

        //LISTAR TODOS LOS ARTISTAS
        usuario1.listarTodosLosArtistas();

        //ASIGNAR ARTISTA A FAVORITOS
        artista2.agregarFavoritos();

        //LISTAR TODOS LOS ARTISTAS FAVORITOS
        usuario1.listarTodosLosArtistasFavoritos();



    }
}
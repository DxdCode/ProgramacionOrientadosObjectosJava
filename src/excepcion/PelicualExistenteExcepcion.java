package excepcion;

public class PelicualExistenteExcepcion extends RuntimeException{
    public PelicualExistenteExcepcion(String titulo) {
        super("La pelicula " + titulo + " ya existe.");
    }
}

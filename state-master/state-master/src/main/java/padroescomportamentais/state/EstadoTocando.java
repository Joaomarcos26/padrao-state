package padroescomportamentais.state;

public class EstadoTocando implements EstadoPlayer {

    @Override
    public String tocar() {
        return "A música já está tocando";
    }

    @Override
    public String pausar() {
        return "Música pausada";
    }

    @Override
    public String parar() {
        return "Música parada";
    }
}
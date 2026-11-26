package padroescomportamentais.state;

public class EstadoPausado implements EstadoPlayer {

    @Override
    public String tocar() {
        return "Retomando a música";
    }

    @Override
    public String pausar() {
        return "A música já está pausada";
    }

    @Override
    public String parar() {
        return "Música parada";
    }
}
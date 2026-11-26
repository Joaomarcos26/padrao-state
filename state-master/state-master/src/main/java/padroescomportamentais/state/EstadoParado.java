package padroescomportamentais.state;

public class EstadoParado implements EstadoPlayer {

    @Override
    public String tocar() {
        return "Iniciando música";
    }

    @Override
    public String pausar() {
        return "Não há música tocando para pausar";
    }

    @Override
    public String parar() {
        return "O player já está parado";
    }
}
package padroescomportamentais.state;

public class PlayerMusica {

    private EstadoPlayer estado;

    public PlayerMusica() {
        this.estado = new EstadoParado();
    }

    public void setEstado(EstadoPlayer estado) {
        this.estado = estado;
    }

    public String tocar() {
        return estado.tocar();
    }

    public String pausar() {
        return estado.pausar();
    }

    public String parar() {
        return estado.parar();
    }
}
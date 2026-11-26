package padroescomportamentais.state;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerMusicaTest {

    @Test
    void deveIniciarParado() {
        PlayerMusica player = new PlayerMusica();

        assertEquals(
                "O player já está parado",
                player.parar()
        );
    }

    @Test
    void deveTocarMusica() {
        PlayerMusica player = new PlayerMusica();
        player.setEstado(new EstadoTocando());

        assertEquals(
                "A música já está tocando",
                player.tocar()
        );
    }

    @Test
    void devePausarMusica() {
        PlayerMusica player = new PlayerMusica();
        player.setEstado(new EstadoTocando());

        assertEquals("Música pausada", player.pausar());
    }

    @Test
    void deveRetomarMusica() {
        PlayerMusica player = new PlayerMusica();
        player.setEstado(new EstadoPausado());

        assertEquals("Retomando a música", player.tocar());
    }

    @Test
    void devePararMusica() {
        PlayerMusica player = new PlayerMusica();
        player.setEstado(new EstadoTocando());

        assertEquals("Música parada", player.parar());
    }
}
package shakeItOff;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.CheckIn;
import model.Usuario;

/**
 * @author Caio
 */
class CheckInTest {

	private CheckIn checkin;
	private Usuario usuario;

	@BeforeEach
	void setup() {
		usuario = new Usuario("João", "joao@email.com", "Minha bio", "123456");
		usuario.setId("USR1");
		checkin = new CheckIn("CHK1", "DSF1", LocalDateTime.now(), usuario.getId(), usuario.getNome(), "Corrida", 30,
				"Alta", 300, 5);
	}

	@Test
	void testCheckInCriar() {
		assertEquals("CHK1", checkin.getId());
		assertEquals("DSF1", checkin.getIdDesafio());
		assertEquals("Corrida", checkin.getAtividade());
		assertEquals(30, checkin.getDuracaoMin());
		assertEquals("Alta", checkin.getIntensidade());
		assertEquals(300, checkin.getCalorias());
		assertEquals(5, checkin.getDistancia());
		assertEquals(0, checkin.getUsuariosCurtiu().size());
	}

	@Test
	void testAdicionarLike() {
		assertEquals(0, checkin.getUsuariosCurtiu().size());
		checkin.adicionarLike();
		checkin.adicionarLike();
		assertEquals(2, checkin.toString().contains("likes: 2") ? 2 : 0);
	}

	@Test
	void testAdicionarUsuarioCurtiu() {
		checkin.adicionarUsuarioCurtiu(usuario);
		List<Usuario> curtiram = checkin.getUsuariosCurtiu();

		assertNotNull(curtiram);
		assertEquals(1, curtiram.size());
		assertEquals("USR1", curtiram.get(0).getId());
		assertEquals("João", curtiram.get(0).getNome());
	}

	@Test
	void testAdicionarComentario() {
		checkin.adicionarComentario("Boa corrida!");
		assertTrue(checkin.toString().contains("Boa corrida!"));
	}

	@Test
	void testCompareTo() {
		CheckIn outro = new CheckIn("CHK2", "DSF1", LocalDateTime.now().plusDays(1), "USR2", "Maria", "Caminhada", 20);
		assertTrue(checkin.compareTo(outro) < 0);
		assertTrue(outro.compareTo(checkin) > 0);
	}
}

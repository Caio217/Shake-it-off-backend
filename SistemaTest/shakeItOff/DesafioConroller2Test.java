package shakeItOff;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controllers.DesafioController;
import controllers.UsuarioController;
import exception.ShakeItOffException;
import java.time.LocalDate;
/**
 * @author Lucas Ricardo Silva 
 */

class DesafioConroller2Test {
	
	private UsuarioController usuarioController;
	private DesafioController desafioController;
	private String usuarioId; 
	private String usuarioId2; 

	@BeforeEach
	void setUp() {
		usuarioController = new UsuarioController();
		desafioController = new DesafioController(usuarioController);
		usuarioId = usuarioController.cadastrarUsuario("Carlos", "carlos@email.com", "Futebol é arte", "123456");
		this.usuarioId2 = usuarioController.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "Nunca Desistir", "123456");
	}
	@Test
	void finalizrDesafioquandoEstaVazio() {
		try {
			this.desafioController.FinalizarDesafio(" ", " ", " "); 
		}catch (ShakeItOffException i) {
			assertEquals("Nao pode adicionar o vazio!", i.getMessage()); 
		}
	}
	
	@Test
	void finalizarDesafioQuandoODesafioNaoExisti() {
		try {
			this.usuarioController.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "Nunca Desistir", "123456"); 
			this.desafioController.FinalizarDesafio("USR1", "123456", "DSF1");
		}
		catch (Exception e) {
			assertEquals("Desafio não encontrado.", e.getMessage()); 
		}
	}
	
	@Test 
	void finalizarDesafioquandoUsuarioNaoCriou() {
		
		this.desafioController.cadastraDesafio("USR1","123456", "Correr", "agora é a melhor hota", LocalDate.now(), LocalDate.now().plusDays(7), 3, "TEMPO");
		String reposta = this.desafioController.FinalizarDesafio(this.usuarioId2,"123456", "DSF1"); 
		assertEquals("Apenas o criador pode finalizar o desafio.",reposta); 
		
	}
}

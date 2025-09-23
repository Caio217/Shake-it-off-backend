package shakeItOff;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controllers.DesafioController;
import controllers.UsuarioController;
import exception.ShakeItOffException;

class US12US13Test {

	public class DesafioControllerUS12US13Test {

	    private UsuarioController usuarioController;
	    private DesafioController desafioController;
	    private String idUser1;
	    private String idUser2;
	    private String idDesafio;

	    @BeforeEach
	    public void setup() {
	        usuarioController = new UsuarioController();
	        desafioController = new DesafioController(usuarioController);

	        // Cadastrar usuários
	        idUser1 = usuarioController.cadastrarUsuario("Carlos", "carlos@email.com", "Bio Carlos", "senha123");
	        idUser2 = usuarioController.cadastrarUsuario("Caio", "caio@email.com", "Bio Caio", "senha456");

	        // Criar desafio
	        idDesafio = desafioController.cadastraDesafio(idUser1, "senha123", "Desafio Teste",
	                "Descrição", LocalDate.now(), LocalDate.now().plusDays(5), 30, "FREQUENCIA");

	        // Usuário 2 entra no desafio
	        desafioController.ingressarNoDesafio(idUser2, "senha456", idDesafio);
	    }

	    @Test
	    public void testCalcularRankingUsuarioValido() {
	        String ranking = desafioController.calcularRankingUsuario(idUser1, "senha123", idDesafio);
	        assertNotNull(ranking);
	    }

	    @Test
	    public void testCalcularRankingUsuarioNaoParticipante() {
	        String idNaoParticipante = usuarioController.cadastrarUsuario("Carol", "carol@email.com", "Bio", "senha789");
	        String resultado = desafioController.calcularRankingUsuario(idNaoParticipante, "senha789", idDesafio);
	        assertEquals("Deve participar do desafio para calcular ranking.", resultado);
	    }

	    @Test
	    public void testCalcularRankingUsuarioDesafioInexistente() {
	        assertThrows(ShakeItOffException.class, () ->
	                desafioController.calcularRankingUsuario(idUser1, "senha123", "DSF999"));
	    }

	    @Test
	    public void testVisualizarRankingDesafioValido() {
	        String ranking = desafioController.visualizarRankingDesafio(idUser1, "senha123", idDesafio, 5);
	        assertTrue(ranking.contains("Desafio Teste"));
	    }

	    @Test
	    public void testVisualizarRankingDesafioTopNInvalido() {
	        assertThrows(ShakeItOffException.class, () ->
	                desafioController.visualizarRankingDesafio(idUser1, "senha123", idDesafio, 0));
	    }

	    @Test
	    public void testVisualizarRankingDesafioUsuarioNaoParticipante() {
	        String idNaoParticipante = usuarioController.cadastrarUsuario("Carol", "carol@email.com", "Bio", "senha789");
	        String resultado = desafioController.visualizarRankingDesafio(idNaoParticipante, "senha789", idDesafio, 5);
	        assertEquals("Deve participar do desafio para visualizar Ranking.", resultado);
	    }

	    @Test
	    public void testGerarRelatorioAtividadesPeriodoValido() {
	        String relatorio = desafioController.gerarRelatorioAtividades(idUser1, "senha123", LocalDate.now(), LocalDate.now());
	        assertNotNull(relatorio);
	    }
	}

}

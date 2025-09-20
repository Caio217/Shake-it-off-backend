package shakeItOff;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controllers.DesafioController;
import controllers.UsuarioController;
import exception.ShakeItOffException;
import java.time.LocalDate;
/**
 * @author Lucas Ricardo Silva 
 */

class DesafioControllerUS10US11Test {
	
	private UsuarioController usuarioController;
	private DesafioController desafioController;
	private String usuarioId; 
	private String usuarioId2; 
	private String usuarioid3; 

	@BeforeEach
	void setUp() {
		usuarioController = new UsuarioController();
		desafioController = new DesafioController(usuarioController);
		usuarioId = usuarioController.cadastrarUsuario("Carlos", "carlos@email.com", "Futebol é arte", "123456");
		this.usuarioId2 = usuarioController.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "Nunca Desistir", "123456");
		this.usuarioid3= usuarioController.cadastrarUsuario("Caio Emanuel Silva ","caioemanuel@gmail.com", "AGORAVAI", "123456");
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
		
		this.desafioController.cadastraDesafio("USR1","123456", "Correr", "Correr", LocalDate.now(), LocalDate.now().plusDays(7), 3, "TEMPO");
		String reposta = this.desafioController.FinalizarDesafio(this.usuarioId2,"123456", "DSF1"); 
		assertEquals("Apenas o criador pode finalizar o desafio.",reposta); 
		
	}
	@Test 
	void finalizaroDesafioAntesDeInicio() {
		DateTimeFormatter formatar = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String dataInicial = LocalDate.now().plusDays(20).format(formatar);  
		String dataFinal = "30/10/2025";
		LocalDate localDataInicial = LocalDate.parse(dataInicial, formatar);
		LocalDate localDatafinal = LocalDate.parse(dataFinal, formatar);
		this.desafioController.cadastraDesafio(this.usuarioId,"123456", "Correr" , "Correr", localDataInicial, localDatafinal, 3, "TEMPO"); 
		String msg = this.desafioController.FinalizarDesafio(this.usuarioId, "123456", "DSF1");
		assertEquals("Não é possível finalizar o desafio nesse momento.", msg); 
		
	}
	@Test
	void finalizarDepoisDoFinal() {
		DateTimeFormatter formatar = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String dataInicial = "07/09/2025"; 
		String dataFinal = "18/09/2025";
		LocalDate localDataInicial = LocalDate.parse(dataInicial, formatar);
		LocalDate localDatafinal = LocalDate.parse(dataFinal, formatar);
		this.desafioController.cadastraDesafio(this.usuarioId,"123456", "Correr" , "Correr", localDataInicial, localDatafinal, 3, "TEMPO");
		String msg = this.desafioController.FinalizarDesafio(this.usuarioId, "123456", "DSF1");
		assertEquals("Não é possível finalizar o desafio nesse momento.", msg); 
		
	}
	@Test 
	void finalizrDesafio() {
		DateTimeFormatter formatar = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String dataInicial = "07/09/2025"; 
		String dataFinal = "18/10/2025";
		LocalDate localDataInicial = LocalDate.parse(dataInicial, formatar);
		LocalDate localDatafinal = LocalDate.parse(dataFinal, formatar);
		this.desafioController.cadastraDesafio(this.usuarioId,"123456", "Correr" , "Correr", localDataInicial, localDatafinal, 3, "TEMPO");
		String resposta = this.desafioController.FinalizarDesafio(this.usuarioId, "123456", "DSF1");
		assertEquals("Desafio finalizado." , resposta); 
		
	}
	@Test
	void CalcularRankingQuandoEstaVazio() {
	try {
		 this.desafioController.calcularRankingUsuario("", "", "");
		 
	}
	catch (Exception e) {
		assertEquals("Nao pode adicionar o vazio!", e.getMessage()); 
	}
	}
	
	
	@Test
	void calcularRanking() {
		
		DateTimeFormatter formatar = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String dataInicial = "07/09/2025"; 
		String dataFinal = "18/10/2025";
		LocalDate localDataInicial = LocalDate.parse(dataInicial, formatar);
		LocalDate localDatafinal = LocalDate.parse(dataFinal, formatar);
		this.desafioController.cadastraDesafio(this.usuarioId,"123456", "Correr" , "Correr", localDataInicial, localDatafinal, 3, "TEMPO");
		desafioController.ingressarNoDesafio("USR2", "123456", "DSF1");
		LocalDateTime agora = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data = agora.format(formatter);
		desafioController.registrarCheckIn("USR2", "123456", "DSF1", data, "corrida", 40, "MODERADA", 130, 12);
		String mensagem = this.desafioController.calcularRankingUsuario("USR2", "123456", "DSF1");
		assertEquals("Ranking calculado.", mensagem); 
	}
	
	@Test
	void calcularRankingQuandoNaoTemDesafio() {
		try {
			this.desafioController.calcularRankingUsuario(usuarioId, "123456", "DSF1"); 
		}catch (ShakeItOffException i){
			assertEquals("Desafio não encontrado.", i.getMessage()); 
			
		}
	}
	@Test 
	void calcularRankingQuandoUsuarioNaoEstaNoDesafio() {
		DateTimeFormatter formatar = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String dataInicial = "07/09/2025"; 
		String dataFinal = "18/10/2025";
		LocalDate localDataInicial = LocalDate.parse(dataInicial, formatar);
		LocalDate localDatafinal = LocalDate.parse(dataFinal, formatar);
		this.desafioController.cadastraDesafio(this.usuarioId,"123456", "Correr" , "Correr", localDataInicial, localDatafinal, 3, "TEMPO");
		desafioController.ingressarNoDesafio("USR2", "123456", "DSF1");
		LocalDateTime agora = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data = agora.format(formatter);
		desafioController.registrarCheckIn("USR2", "123456", "DSF1", data, "BICICLETA", 40, "LEVE", 130, 12);
		String resposta = this.desafioController.calcularRankingUsuario(this.usuarioid3, "123456", "DSF1");
		assertEquals("Deve participar do desafio para calcular ranking.", resposta);
	}
}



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

/**
 * @author Caio
 */

class DesafioControllerCheckinTest {
	private UsuarioController usuarioController;
	private DesafioController desafioController;

	@BeforeEach
	void setUp() {
		usuarioController = new UsuarioController();
		desafioController = new DesafioController(usuarioController);
		usuarioController.cadastrarUsuario("Caio", "Teste@Gmail", "Deus no comando", "senha123");
		desafioController.cadastraDesafio("USR1", "senha123", "corrida", "seja saudavel", LocalDate.now(),
				LocalDate.now().plusDays(10), 10, "tempo");
	}

	@Test
	void testRegistrarCheckInSucesso() {
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		LocalDateTime agora = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data = agora.format(formatter);
		String chk = desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data, "corrida", 40, "MODERADA",
				130, 12);
		assertEquals("CHK1", chk);
	}

	@Test
	void testRegistrarCheckInUsuarioNaoParticipa() {
		usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		try {
			LocalDateTime agora = LocalDateTime.now();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data = agora.format(formatter);
			desafioController.registrarCheckIn("USR2", "654321", "DSF1", data, "corrida", 40, "MODERADA", 130, 12);
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Usuário não participa do desafio.", e.getMessage());
		}
	}

	@Test
	void testRegistrarCheckInFalhaAutenticacao() {
		usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		try {
			LocalDateTime agora = LocalDateTime.now();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data = agora.format(formatter);
			desafioController.registrarCheckIn("USR2", "000000", "DSF1", data, "corrida", 40, "MODERADA", 130, 12);
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Erro de autenticação de usuário: a senha não corresponde ao Id do usuário.", e.getMessage());
		}
	}

	@Test
	void testRegistrarCheckIntensidadeInvalida() {
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		try {
			LocalDateTime agora = LocalDateTime.now();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data = agora.format(formatter);
			desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data, "corrida", 40, "FORTE", 300, 8);
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Entrada inválida!", e.getMessage());
		}
	}

	@Test
	void testRegistrarCheckCaloriaInvalida() {
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		try {
			LocalDateTime agora = LocalDateTime.now();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data = agora.format(formatter);
			desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data, "corrida", 40, "LEVE", -1000, 8);
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Calorias não pode ser negativo.", e.getMessage());
		}
	}

	@Test
	void testRegistrarCheckDistanciaInvalida() {
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		try {
			LocalDateTime agora = LocalDateTime.now();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data = agora.format(formatter);
			desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data, "corrida", 40, "LEVE", 100, -30);
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Distancia não pode ser negativo.", e.getMessage());
		}
	}

	@Test
	void testRegistrarCheckDuracaoInvalida() {
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		try {
			LocalDateTime agora = LocalDateTime.now();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data = agora.format(formatter);
			desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data, "corrida", -20, "LEVE", 100, -30);
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Duração deve ser positiva.", e.getMessage());
		}
	}

	@Test
	void testRegistrarCheckInSemIntesidadeCaloriaDistancia() {
		usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		desafioController.ingressarNoDesafio("USR2", "654321", "DSF1");
		LocalDateTime agora = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data = agora.format(formatter);
		String resultado = desafioController.registrarCheckIn("USR2", "654321", "DSF1", data, "corrida", 40, "", 0, 0);
		String esperado = "CHK1";
		assertEquals(esperado, resultado);

	}

	@Test
	void testRegistrarCheckInForaPeriodo() {
		desafioController.cadastraDesafio("USR1", "senha123", "Maratona", "desc", LocalDate.now().minusDays(5),
				LocalDate.now().minusDays(1), 10, "distancia");
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF2");
		try {
			LocalDateTime agora = LocalDateTime.now();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data = agora.format(formatter);
			desafioController.registrarCheckIn("USR1", "senha123", "DSF2", data, "corrida", 40, "alta", 300, 8);
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Fora do período do desafio.", e.getMessage());
		}
	}

	@Test
	void testRegistrarCheckInDataInvalida() {
		desafioController.cadastraDesafio("USR1", "senha123", "Treino", "desc", LocalDate.now(),
				LocalDate.now().plusDays(2), 5, "tempo");
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF2");

		try {
			LocalDateTime agora = LocalDateTime.now().minusDays(1);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data = agora.format(formatter);
			desafioController.registrarCheckIn("USR1", "senha123", "DSF2", data, "corrida", 25, "leve", 100, 3);
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Check-in só pode ser hoje.", e.getMessage());
		}
	}

	@Test
	void testListarCheckinFalhaAutenticacao() {
		usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		try {
			LocalDateTime agora = LocalDateTime.now();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data = agora.format(formatter);
			desafioController.registrarCheckIn("USR2", "000000", "DSF1", data, "corrida", 40, "ALTA", 234, 23);
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Erro de autenticação de usuário: a senha não corresponde ao Id do usuário.", e.getMessage());
		}
	}

	@Test
	void testListarCheckinsDesafioSemCheckins() {
		String resp = desafioController.listarCheckinsDesafio("USR1", "senha123", "DSF1");
		assertEquals("Ainda não houve registro de check-in.", resp);
	}

	@Test
	void testListarCheckinsDesafioComCheckin() {
		desafioController.cadastraDesafio("USR1", "senha123", "Corrida", "desc", LocalDate.now(),
				LocalDate.now().plusDays(2), 5, "tempo");
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF2");

		LocalDateTime agora = LocalDateTime.now().withHour(10).withMinute(0).withSecond(0).withNano(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data = agora.format(formatter);
		desafioController.registrarCheckIn("USR1", "senha123", "DSF2", data, "corrida", 50, "alta", 300, 6);

		String resp = desafioController.listarCheckinsDesafio("USR1", "senha123", "DSF2");

		assertEquals(
				"[CHK1] " + data
						+ " - [USR1] Caio - corrida - 50min - INTENSIDADE: alta - 300 kcal\nlikes: 0\nComentários:",
				resp);
	}

	@Test
	void testListarCheckInSemIntesidadeCaloriaDistancia() {
		usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		desafioController.ingressarNoDesafio("USR2", "654321", "DSF1");
		LocalDateTime agora = LocalDateTime.now().withHour(10).withMinute(0).withSecond(0).withNano(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data = agora.format(formatter);
		desafioController.registrarCheckIn("USR2", "654321", "DSF1", data, "corrida", 40, "", 0, 0);
		String resultado = desafioController.listarCheckinsDesafio("USR2", "654321", "DSF1");
		String esperado = "[CHK1] " + data
				+ " - [USR2] Ana - corrida - 40min - INTENSIDADE:  - 0 kcal\nlikes: 0\nComentários:";
		assertEquals(esperado, resultado);
	}

	@Test
	void testListarCheckinsDesafioComMultiplosCheckins() {
		desafioController.cadastraDesafio("USR1", "senha123", "Treino Força", "desc", LocalDate.now(),
				LocalDate.now().plusDays(5), 5, "tempo");
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF2");

		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		LocalDateTime d2 = d1.plusHours(2);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		String data2 = d2.format(formatter);
		desafioController.registrarCheckIn("USR1", "senha123", "DSF2", data1, "musculação", 60, "moderada", 250, 4);
		desafioController.registrarCheckIn("USR1", "senha123", "DSF2", data2, "musculação", 30, "alta", 200, 2);

		String resp = desafioController.listarCheckinsDesafio("USR1", "senha123", "DSF2");

		String esperado = "[CHK1] " + data1
				+ " - [USR1] Caio - musculação - 60min - INTENSIDADE: moderada - 250 kcal\nlikes: 0\nComentários:\n"
				+ "[CHK2] " + data2
				+ " - [USR1] Caio - musculação - 30min - INTENSIDADE: alta - 200 kcal\nlikes: 0\nComentários:";

		assertEquals(esperado, resp);
	}

	@Test
	void testListarCheckinsSemParticiparDesafioSendoCriador() {
		desafioController.cadastraDesafio("USR1", "senha123", "Corrida", "desc", LocalDate.now(),
				LocalDate.now().plusDays(2), 5, "frequencia");
		usuarioController.cadastrarUsuario("Ana", "ana@gmail.com", "bio", "654321");
		LocalDateTime agora = LocalDateTime.now().withHour(10).withMinute(0).withSecond(0).withNano(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data = agora.format(formatter);
		desafioController.ingressarNoDesafio("USR2", "654321", "DSF2");
		desafioController.registrarCheckIn("USR2", "654321", "DSF2", data, "corrida", 50, "alta", 300, 6);
		String resp = desafioController.listarCheckinsDesafio("USR1", "senha123", "DSF2");
		String esperado = "[CHK1] " + data
				+ " - [USR2] Ana - corrida - 50min - INTENSIDADE: alta - 300 kcal\nlikes: 0\nComentários:";
		assertEquals(esperado, resp);
	}

	@Test
	void testListarCheckinsUsuarioNaoExiste() {
		String resp = desafioController.listarCheckinsUsuario("USR1", "senha123", "USR99");
		assertEquals("Usuário não participa de nenhum desafio.", resp);
	}

	@Test
	void testListarCheckinsUsuarioNaoParticipaDeDesafio() {
		usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		String resp = desafioController.listarCheckinsUsuario("USR1", "senha123", "USR2");
		assertEquals("Usuário não participa de nenhum desafio.", resp);
	}

	@Test
	void testListarCheckinsUsuarioSemCheckins() {
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		String resp = desafioController.listarCheckinsUsuario("USR1", "senha123", "USR1");
		assertEquals("Ainda não houve registro de check-in.", resp);
	}

	@Test
	void testListarCheckinsUsuarioComCheckinsFormatoCorreto() {
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");

		LocalDateTime agora = LocalDateTime.now().withSecond(0).withNano(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data = agora.format(formatter);
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data, "corrida", 30, "moderada", 200, 5);

		String resp = desafioController.listarCheckinsUsuario("USR1", "senha123", "USR1");

		String esperado = "[CHK1] " + data
				+ " - [USR1] Caio - corrida - 30min - INTENSIDADE: moderada - 200 kcal\nlikes: 0\nComentários:\n"
				+ "Desafio: corrida";

		assertEquals(esperado, resp);
	}

	@Test
	void testListarCheckinsUsuarioFalhaAutenticacao() {
		try {
			desafioController.listarCheckinsUsuario("USR1", "senhaErrada", "USR1");
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Erro de autenticação de usuário: a senha não corresponde ao Id do usuário.", e.getMessage());
		}
	}

	@Test
	void testListarCheckinsUsuarioOrdenadosPorData() {
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");

		LocalDateTime d1 = LocalDateTime.now().withHour(10).withMinute(0).withSecond(0).withNano(0);
		LocalDateTime d2 = d1.plusHours(2);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		String data2 = d2.format(formatter);
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "moderada", 150, 3);
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data2, "corrida", 40, "alta", 300, 6);

		String resp = desafioController.listarCheckinsUsuario("USR1", "senha123", "USR1");

		assertTrue(resp.indexOf(data1.toString()) < resp.indexOf(data2.toString()));
	}

	@Test
	void testListarCheckinsUsuarioComMultiplosCheckins() {
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");

		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		LocalDateTime d2 = d1.plusHours(2);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		String data2 = d2.format(formatter);
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data2, "corrida", 40, "alta", 300, 6);

		String resp = desafioController.listarCheckinsUsuario("USR1", "senha123", "USR1");

		String esperado = "[CHK1] " + data1
				+ " - [USR1] Caio - corrida - 20min - INTENSIDADE: leve - 120 kcal\nlikes: 0\nComentários:"
				+ "\nDesafio: corrida\n" + "[CHK2] " + data2
				+ " - [USR1] Caio - corrida - 40min - INTENSIDADE: alta - 300 kcal\nlikes: 0\nComentários:"
				+ "\nDesafio: corrida";

		assertEquals(esperado, resp);
	}

	@Test
	void testCurtirCheckinFalhaAutenticacao() {
		try {
			usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
			desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
			desafioController.ingressarNoDesafio("USR2", "654321", "DSF1");
			LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data1 = d1.format(formatter);
			desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
			desafioController.curtirCheckin("USR1", "654321", "DSF1", "CHK1");
		} catch (ShakeItOffException e) {
			assertEquals("Erro de autenticação de usuário: a senha não corresponde ao Id do usuário.", e.getMessage());
		}
	}

	@Test
	void testCurtirCheckinSemParticiparDesafio() {
		usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		String saida = desafioController.curtirCheckin("USR2", "654321", "DSF1", "CHK1");
		assertEquals("Deve participar do desafio para curtir check in dele.", saida);
	}

	@Test
	void testCurtirCheckinDesafioNaoExiste() {
		try {
			desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
			LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data1 = d1.format(formatter);
			desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
			desafioController.curtirCheckin("USR1", "senha123", "DSF9", "CHK1");
		} catch (ShakeItOffException e) {
			assertEquals("Desafio não existe!", e.getMessage());
		}
	}

	@Test
	void testCurtirCheckinNaoExiste() {
		try {
			desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
			LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data1 = d1.format(formatter);
			desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
			desafioController.curtirCheckin("USR1", "senha123", "DSF1", "CHK4");
		} catch (ShakeItOffException e) {
			assertEquals("Checkin não existe!", e.getMessage());
		}
	}

	@Test
	void testCurtirCheckinComSucesso() {
		usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		desafioController.ingressarNoDesafio("USR2", "654321", "DSF1");
		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
		String saida = desafioController.curtirCheckin("USR2", "654321", "DSF1", "CHK1");
		assertEquals("Checkin curtido com sucesso!", saida);
	}

	@Test
	void testCurtirCheckinDuasVezes() {
		usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		desafioController.ingressarNoDesafio("USR2", "654321", "DSF1");
		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
		desafioController.curtirCheckin("USR2", "654321", "DSF1", "CHK1");
		try {
			desafioController.curtirCheckin("USR2", "654321", "DSF1", "CHK1");
		} catch (ShakeItOffException e) {
			assertEquals("Usuario só pode curtir uma vez um Checkin.", e.getMessage());
		}
	}

	@Test
	void testCurtirCheckinExibicaoLikes() {
		usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		desafioController.ingressarNoDesafio("USR2", "654321", "DSF1");
		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
		desafioController.curtirCheckin("USR2", "654321", "DSF1", "CHK1");
		String saida = desafioController.listarCheckinsDesafio("USR1", "senha123", "DSF1");
		String esperado = "[CHK1] " + data1
				+ " - [USR1] Caio - corrida - 20min - INTENSIDADE: leve - 120 kcal\nlikes: 1\nComentários:";
		assertEquals(esperado, saida);
	}

	@Test
	void testComentarCheckinFalhaAutenticacao() {
		try {
			desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
			LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data1 = d1.format(formatter);
			desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
			desafioController.comentarCheckin("USR1", "654321", "DSF1", "CHK1", "So correndo kk");
		} catch (ShakeItOffException e) {
			assertEquals("Erro de autenticação de usuário: a senha não corresponde ao Id do usuário.", e.getMessage());
		}
	}

	@Test
	void testComentarCheckinDesafioNaoExiste() {
		try {
			desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
			LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data1 = d1.format(formatter);
			desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
			desafioController.comentarCheckin("USR1", "senha123", "DSF7", "CHK1", "So correndo kk");
		} catch (ShakeItOffException e) {
			assertEquals("Desafio não existe!", e.getMessage());
		}
	}

	@Test
	void testComentarCheckinNaoExiste() {
		try {
			desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
			LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data1 = d1.format(formatter);
			desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
			desafioController.comentarCheckin("USR1", "senha123", "DSF1", "CHK6", "So correndo kk");
		} catch (ShakeItOffException e) {
			assertEquals("Checkin não existe!", e.getMessage());
		}
	}

	@Test
	void testComentarCheckinSemParticiparDesafio() {
		usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		String saida = desafioController.comentarCheckin("USR2", "654321", "DSF1", "CHK1", "Bora pra cima!");
		assertEquals("Deve participar do desafio para comentar check in dele.", saida);
	}

	@Test
	void testComentarCheckinVazio() {
		usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		desafioController.ingressarNoDesafio("USR2", "654321", "DSF1");
		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
		String saida = desafioController.comentarCheckin("USR2", "654321", "DSF1", "CHK1", " ");
		assertEquals("Comentário não pode ser vazio.", saida);
	}

	@Test
	void testComentarCheckinComSucesso() {
		usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		desafioController.ingressarNoDesafio("USR2", "654321", "DSF1");
		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
		String saida = desafioController.comentarCheckin("USR2", "654321", "DSF1", "CHK1", "Bora pra cima!");
		assertEquals("\n- USR2 Ana: Bora pra cima!", saida);
	}

	@Test
	void testComentarCheckinComSucessoExibicao() {
		usuarioController.cadastrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		desafioController.ingressarNoDesafio("USR2", "654321", "DSF1");
		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
		desafioController.comentarCheckin("USR2", "654321", "DSF1", "CHK1", "Bora pra cima!");
		String saida = desafioController.listarCheckinsDesafio("USR1", "senha123", "DSF1");
		String esperado = "[CHK1] " + data1
				+ " - [USR1] Caio - corrida - 20min - INTENSIDADE: leve - 120 kcal\nlikes: 0\nComentários:\n- USR2 Ana: Bora pra cima!";
		assertEquals(esperado, saida);
	}
	
	@Test
	void testRegistrarCheckinVazio() {
		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		try {
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "  ", 20, "leve", 120, 3);
		} catch(ShakeItOffException e) {
			assertEquals("Não pode adicionar o vazio!", e.getMessage());
		}
	}
	
	@Test
	void testListarCheckinDesafioVazio() {
		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
		try {
		desafioController.listarCheckinsDesafio("USR1", "senha123", "  ");
		} catch(ShakeItOffException e) {
			assertEquals("Não pode adicionar o vazio!", e.getMessage());
		}
	}
	
	@Test
	void testListarCheckinUsuarioVazio() {
		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
		try {
		desafioController.listarCheckinsUsuario("USR1", "senha123", "  ");
		} catch(ShakeItOffException e) {
			assertEquals("Não pode adicionar o vazio!", e.getMessage());
		}
	}
	
	@Test
	void testRegistrarCheckinDuracaoMinInvalida() {
		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		try {
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "  ", -5, "leve", 120, 3);
		} catch(ShakeItOffException e) {
			assertEquals("Duração deve ser positiva.", e.getMessage());
		}
	}
	@Test
	void testRegistrarCheckinCaloriasInvalida() {
		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		try {
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "  ", 10, "leve", -100, 3);
		} catch(ShakeItOffException e) {
			assertEquals("Calorias não pode ser negativo.", e.getMessage());
		}
	}
	@Test
	void testRegistrarCheckinDistanciaInvalida() {
		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data1 = d1.format(formatter);
		desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
		try {
		desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "  ", 10, "leve", 100, -3);
		} catch(ShakeItOffException e) {
			assertEquals("Distancia não pode ser negativo.", e.getMessage());
		}
	}
	
	@Test
	void testCurtirCheckinVazio() {
		try {
			desafioController.ingressarNoDesafio("USR1", "senha123", "DSF1");
			LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String data1 = d1.format(formatter);
			desafioController.registrarCheckIn("USR1", "senha123", "DSF1", data1, "corrida", 20, "leve", 120, 3);
			desafioController.curtirCheckin("USR1", "senha123", " ", "CHK4");
		} catch (ShakeItOffException e) {
			assertEquals("Nao pode adicionar o vazio!", e.getMessage());
		}
	}
	
}

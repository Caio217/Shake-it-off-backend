package shakeItOff;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exception.ShakeItOffException;

/**
 * @author Caio
 */

class FacadeCheckinTest {
	private ShakeItOffFacade facade;

	@BeforeEach
	void setUp() {
		facade = new ShakeItOffFacade();
		facade.registrarUsuario("Caio", "Teste@Gmail", "Deus no comando", "senha123");
		facade.criarDesafio("USR1", "senha123", "corrida", "seja saudavel", LocalDate.now(),
				LocalDate.now().plusDays(10), 10, "tempo");
	}

	@Test
	void testRegistrarCheckInSucesso() {
		facade.ingressarNoDesafio("USR1", "senha123", "DSF1");
		String chk = facade.registrarCheckin("USR1", "senha123", "DSF1", LocalDateTime.now(), "corrida", 40, "MODERADA",
				130, 12);
		assertEquals("CHK1", chk);
	}

	@Test
	void testRegistrarCheckInUsuarioNaoParticipa() {
		facade.registrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		try {
			facade.registrarCheckin("USR2", "654321", "DSF1", LocalDateTime.now(), "corrida", 40, "MODERADA", 130, 12);
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Usuário não participa do desafio.", e.getMessage());
		}
	}

	@Test
	void testRegistrarCheckInFalhaAutenticacao() {
		facade.registrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		try {
			facade.registrarCheckin("USR2", "000000", "DSF1", LocalDateTime.now(), "corrida", 40, "MODERADA", 130, 12);
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Erro de autenticação de usuário: a senha não corresponde ao Id do usuário.", e.getMessage());
		}
	}

	@Test
	void testRegistrarCheckInSemIntesidadeCaloriaDistancia() {
		facade.registrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		facade.ingressarNoDesafio("USR2", "654321", "DSF1");
		LocalDateTime data = LocalDateTime.now().withHour(10).withMinute(0).withSecond(0).withNano(0);
		String resultado = facade.registrarCheckin("USR2", "654321", "DSF1", data, "corrida", 40, "", 0, 0);
		String esperado = "CHK1";
		assertEquals(esperado, resultado);

	}

	@Test
	void testRegistrarCheckInForaPeriodo() {
		facade.criarDesafio("USR1", "senha123", "Maratona", "desc", LocalDate.now().minusDays(5),
				LocalDate.now().minusDays(1), 10, "distancia");
		facade.ingressarNoDesafio("USR1", "senha123", "DSF2");
		try {
			facade.registrarCheckin("USR1", "senha123", "DSF2", LocalDateTime.now(), "corrida", 40, "alta", 300, 8);
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Fora do período do desafio.", e.getMessage());
		}
	}

	@Test
	void testRegistrarCheckInDataInvalida() {
		facade.criarDesafio("USR1", "senha123", "Treino", "desc", LocalDate.now(), LocalDate.now().plusDays(2), 5,
				"tempo");
		facade.ingressarNoDesafio("USR1", "senha123", "DSF2");

		try {
			facade.registrarCheckin("USR1", "senha123", "DSF2", LocalDateTime.now().minusDays(1), "corrida", 25, "leve",
					100, 3);
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Check-in só pode ser hoje.", e.getMessage());
		}
	}

	@Test
	void testListarCheckinFalhaAutenticacao() {
		facade.registrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		try {
			facade.registrarCheckin("USR2", "000000", "DSF1", LocalDateTime.now(), "corrida", 40, "ALTA", 234, 23);
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Erro de autenticação de usuário: a senha não corresponde ao Id do usuário.", e.getMessage());
		}
	}

	@Test
	void testListarCheckinsDesafioSemCheckins() {
		String resp = facade.listarCheckinsDoDesafio("USR1", "senha123", "DSF1");
		assertEquals("Ainda não houve registro de check-in.", resp);
	}

	@Test
	void testListarCheckinsDesafioComCheckin() {
		facade.criarDesafio("USR1", "senha123", "Corrida", "desc", LocalDate.now(), LocalDate.now().plusDays(2), 5,
				"tempo");
		facade.ingressarNoDesafio("USR1", "senha123", "DSF2");

		LocalDateTime data = LocalDateTime.now().withHour(10).withMinute(0).withSecond(0).withNano(0);

		facade.registrarCheckin("USR1", "senha123", "DSF2", data, "corrida", 50, "alta", 300, 6);

		String resp = facade.listarCheckinsDoDesafio("USR1", "senha123", "DSF2");

		assertEquals("[CHK1] " + data + " - [USR1] Caio - corrida - 50min - INTENSIDADE: alta - 300 kcal", resp);
	}

	@Test
	void testListarCheckInSemIntesidadeCaloriaDistancia() {
		facade.registrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		facade.ingressarNoDesafio("USR2", "654321", "DSF1");
		LocalDateTime data = LocalDateTime.now().withHour(10).withMinute(0).withSecond(0).withNano(0);
		facade.registrarCheckin("USR2", "654321", "DSF1", data, "corrida", 40, "", 0, 0);
		String resultado = facade.listarCheckinsDoDesafio("USR2", "654321", "DSF1");
		String esperado = "[CHK1] " + data + " - [USR2] Ana - corrida - 40min - INTENSIDADE:  - 0 kcal";
		assertEquals(esperado, resultado);
	}

	@Test
	void testListarCheckinsDesafioComMultiplosCheckins() {
		facade.criarDesafio("USR1", "senha123", "Treino Força", "desc", LocalDate.now(), LocalDate.now().plusDays(5), 5,
				"tempo");
		facade.ingressarNoDesafio("USR1", "senha123", "DSF2");

		LocalDateTime d1 = LocalDateTime.now();
		LocalDateTime d2 = d1.plusHours(2);

		facade.registrarCheckin("USR1", "senha123", "DSF2", d1, "musculação", 60, "moderada", 250, 4);
		facade.registrarCheckin("USR1", "senha123", "DSF2", d2, "musculação", 30, "alta", 200, 2);

		String resp = facade.listarCheckinsDoDesafio("USR1", "senha123", "DSF2");

		String esperado = "[CHK1] " + d1 + " - [USR1] Caio - musculação - 60min - INTENSIDADE: moderada - 250 kcal\n"
				+ "[CHK2] " + d2 + " - [USR1] Caio - musculação - 30min - INTENSIDADE: alta - 200 kcal";

		assertEquals(esperado, resp);
	}

	@Test
	void testListarCheckinsSemParticiparDesafioSendoCriador() {
		facade.criarDesafio("USR1", "senha123", "Corrida", "desc", LocalDate.now(), LocalDate.now().plusDays(2), 5,
				"frequencia");
		facade.registrarUsuario("Ana", "ana@gmail.com", "bio", "654321");
		LocalDateTime data = LocalDateTime.now().withHour(10).withMinute(0).withSecond(0).withNano(0);
		facade.ingressarNoDesafio("USR2", "654321", "DSF2");
		facade.registrarCheckin("USR2", "654321", "DSF2", data, "corrida", 50, "alta", 300, 6);
		String resp = facade.listarCheckinsDoDesafio("USR1", "senha123", "DSF2");
		String esperado = "[CHK1] " + data + " - [USR2] Ana - corrida - 50min - INTENSIDADE: alta - 300 kcal";
		assertEquals(esperado, resp);
	}

	@Test
	void testListarCheckinsUsuarioNaoExiste() {
		String resp = facade.listarCheckinsDoUsuario("USR1", "senha123", "USR99");
		assertEquals("Usuário não participa de nenhum desafio.", resp);
	}

	@Test
	void testListarCheckinsUsuarioNaoParticipaDeDesafio() {
		facade.registrarUsuario("Ana", "ana@mail.com", "bio", "654321");
		String resp = facade.listarCheckinsDoUsuario("USR1", "senha123", "USR2");
		assertEquals("Usuário não participa de nenhum desafio.", resp);
	}

	@Test
	void testListarCheckinsUsuarioSemCheckins() {
		facade.ingressarNoDesafio("USR1", "senha123", "DSF1");
		String resp = facade.listarCheckinsDoUsuario("USR1", "senha123", "USR1");
		assertEquals("Ainda não houve registro de check-in.", resp);
	}

	@Test
	void testListarCheckinsUsuarioComCheckinsFormatoCorreto() {
		facade.ingressarNoDesafio("USR1", "senha123", "DSF1");

		LocalDateTime data = LocalDateTime.now().withSecond(0).withNano(0);

		facade.registrarCheckin("USR1", "senha123", "DSF1", data, "corrida", 30, "moderada", 200, 5);

		String resp = facade.listarCheckinsDoUsuario("USR1", "senha123", "USR1");

		String esperado = "[CHK1] " + data + " - [USR1] Caio - corrida - 30min - INTENSIDADE: moderada - 200 kcal\n"
				+ "Desafio: corrida";

		assertEquals(esperado, resp);
	}

	@Test
	void testListarCheckinsUsuarioFalhaAutenticacao() {
		try {
			facade.listarCheckinsDoUsuario("USR1", "senhaErrada", "USR1");
			fail("Era esperado lançar ShakeItOffException");
		} catch (ShakeItOffException e) {
			assertEquals("Erro de autenticação de usuário: a senha não corresponde ao Id do usuário.", e.getMessage());
		}
	}

	@Test
	void testListarCheckinsUsuarioOrdenadosPorData() {
		facade.ingressarNoDesafio("USR1", "senha123", "DSF1");

		LocalDateTime d1 = LocalDateTime.now().withHour(10).withMinute(0).withSecond(0).withNano(0);

		LocalDateTime d2 = d1.plusHours(2);

		facade.registrarCheckin("USR1", "senha123", "DSF1", d1, "corrida", 20, "moderada", 150, 3);
		facade.registrarCheckin("USR1", "senha123", "DSF1", d2, "corrida", 40, "alta", 300, 6);

		String resp = facade.listarCheckinsDoUsuario("USR1", "senha123", "USR1");

		assertTrue(resp.indexOf(d1.toString()) < resp.indexOf(d2.toString())); 
	}

	@Test
	void testListarCheckinsUsuarioComMultiplosCheckins() {
		facade.ingressarNoDesafio("USR1", "senha123", "DSF1");

		LocalDateTime d1 = LocalDateTime.now().withSecond(0).withNano(0).withHour(9).withMinute(0);
		LocalDateTime d2 = d1.plusHours(2);

		facade.registrarCheckin("USR1", "senha123", "DSF1", d1, "corrida", 20, "leve", 120, 3);
		facade.registrarCheckin("USR1", "senha123", "DSF1", d2, "corrida", 40, "alta", 300, 6);

		String resp = facade.listarCheckinsDoUsuario("USR1", "senha123", "USR1");

		String esperado = "[CHK1] " + d1 + " - [USR1] Caio - corrida - 20min - INTENSIDADE: leve - 120 kcal\n"
				+ "Desafio: corrida\n" + "[CHK2] " + d2
				+ " - [USR1] Caio - corrida - 40min - INTENSIDADE: alta - 300 kcal\n" + "Desafio: corrida";

		assertEquals(esperado, resp);
	}

}

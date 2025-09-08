package shakeItOff;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exception.ShakeItOffException;
import model.Usuario;

/**
 * @author CARLOS EMANOEL BARBOSA SANTOS
 */

class FacadeDesafioTest {
	private ShakeItOffFacade facade;
	private Usuario usuario1; 
	private Usuario usuario2;
	//private Usuario usuario3;
	//private Usuario usuario4;
	
	@BeforeEach
	void setUp(){
		this.facade= new ShakeItOffFacade(); 
		this.usuario1 = new Usuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir");
		this.usuario2 = new Usuario("Carlos Emanoel","kakadeus8@gmail.com","070405","Deus é Fiel");
	}
	
	@Test
	void testCadastrarDesafioComDadosValidos() {
        String idUsuario = facade.registrarUsuario("Carlos Emanoel", "kakadeus8@gmail.com", "070405", "Deus é Fiel");

        String idDesafio = facade.criarDesafio(idUsuario, "070405", "Desafio X", "descrição",
                LocalDate.now(), LocalDate.now().plusDays(7), 10, "SIMPLES");

        assertNotNull(idDesafio);
        assertTrue(idDesafio.startsWith("DSF"));
    }

    @Test
	void testCadastrarDesafioComMetaInvalida() {
    	ShakeItOffException ex = assertThrows(ShakeItOffException.class, () -> {
    	facade.criarDesafio("Carlos Emanoel","kakadeus8@gmail.com","070405","Deus é Fiel",
                LocalDate.now(), LocalDate.now().plusDays(7), 0, "SIMPLES");
    });
    assertEquals("Meta não existe!!", ex.getMessage());
    }

    @Test
	void testCadastrarDesafioComDatasInvalidas() {
    	ShakeItOffException ex = assertThrows(ShakeItOffException.class, () -> {
    		facade.criarDesafio("Carlos Emanoel","kakadeus8@gmail.com","070405","Deus é Fiel",
    				LocalDate.now().plusDays(10), LocalDate.now(), 5, "SIMPLES");
    	});
    	assertEquals("Data inicial não pode ser depois da data final!", ex.getMessage());
    }

    @Test
    void testIngressarEmDesafioValido() {
        String idUsuario = facade.registrarUsuario("Carlos Emanoel", "k@k.com", "070405", "bio");

        String idDesafio = facade.criarDesafio(idUsuario, "070405", "Desafio Corrida", "desc",
                LocalDate.now().minusDays(1), LocalDate.now().plusDays(5), 5, "SIMPLES");

        String resposta = facade.ingressarNoDesafio(idUsuario, "070405", idDesafio);

        assertEquals("Você está participando!", resposta);
    }

	@Test
    void testIngressarEmDesafioForaDoPeriodo() {
        String idUsuario = facade.registrarUsuario("Carlos Emanoel", "k@k.com", "070405", "bio");

        String idDesafio = facade.criarDesafio(idUsuario, "070405", "Desafio Corrida", "desc",
                LocalDate.now().plusDays(5), LocalDate.now().plusDays(10), 5, "SIMPLES");

        String resposta = facade.ingressarNoDesafio(idUsuario, "070405", idDesafio);

        assertEquals("Não foi possível entrar no desafio.", resposta);
    }

	@Test
    public void testListarDesafiosComSucesso() {
        	facade.criarDesafio(
                "joao123", "senha",
                "Desafio", "Teste",
                LocalDate.now(), LocalDate.now().plusDays(1),
                100, "SOMA");

        String lista = facade.listarDesafios("joao123", "senha");
        assertTrue(lista.contains("Desafio"));
        assertTrue(lista.contains("Participantes: 0"));
    }

	@Test
    public void testListarDesafiosAtivosComSucesso() {
        	facade.criarDesafio(
                "joao123", "senha",
                "Desafio", "Teste",
                LocalDate.now().minusDays(1), LocalDate.now().plusDays(1),
                100, "SOMA");

        String lista = facade.listarDesafiosAtivos("joao123", "senha");
        assertTrue(lista.contains("Desafio"));
    }
	
	@Test
	void testListarDesafiosAtivosSemDesafioAtivo() {
        String idUsuario = facade.registrarUsuario("Carlos Emanoel", "k@k.com", "070405", "bio");

        facade.criarDesafio(idUsuario, "070405", "Desafio 1", "desc",
                LocalDate.now().plusDays(5), LocalDate.now().plusDays(10), 5, "SIMPLES");

        String lista = facade.listarDesafiosAtivos(idUsuario, "070405");

        assertEquals("Nenhum desafio ativo no momento.", lista);
    }
	
	@Test
	void testNaoPermiteCadastrarUsuarioComCamposVazios() {
		ShakeItOffException ex = assertThrows(ShakeItOffException.class, () -> {
    	facade.registrarUsuario(" ", "k@k.com", "070405", "bio");
		});
		assertEquals("Nao pode adicionar vazio!", ex.getMessage());
	}

	@Test
	void testNaoPermiteSenhaComMenosDeSeisCaracteres() {
		ShakeItOffException ex = assertThrows(ShakeItOffException.class, () -> {
    	facade.registrarUsuario("Carlos", "kakadeus8@gmail.com", "0704", "Deus é Fiel");
		});
		assertEquals("Senha precisa ter pelo menos seis caracteres!", ex.getMessage());
		}

	@Test
	void testNaoPermiteEmailDuplicado() {
		facade.registrarUsuario("Carlos Emanoel","kakadeus8@gmail.com","070405","Deus é Fiel");
		String resposta = facade.registrarUsuario("Carlos Emanoel","kakadeus8@gmail.com","070405","Deus é Fiel");
		assertEquals("Email já cadastrado.", resposta);
	}
}

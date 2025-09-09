package shakeItOff;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controllers.DesafioController;
import controllers.UsuarioController;
import exception.ShakeItOffException;
import model.Desafio;
import model.Usuario;

/**
 * @author CARLOS EMANOEL BARBOSA SANTOS
 */

class DesafioControllerTest {
	private UsuarioController usuarioController;
    private DesafioController desafioController;
    private String usuarioId;

    @BeforeEach
    void setUp() {
        usuarioController = new UsuarioController();
        desafioController = new DesafioController(usuarioController);

        usuarioId = usuarioController.cadastrarUsuario("Carlos", "carlos@email.com", "123456", "Futebol é arte");
    }

    @Test
    void testCadastrarDesafioComSucesso() {
        String id = desafioController.cadastraDesafio(
        usuarioId, "123456","Desafio corrida", "canhar corrida",LocalDate.now(), LocalDate.now().plusDays(7), 30, "distancia");

        assertNotNull(id);
        assertTrue(desafioController.getDesafiantes().containsKey(id));
    }

    @Test
    void testCadastrarDesafioComDataInvalida() {
        assertThrows(ShakeItOffException.class, () -> desafioController.cadastraDesafio(usuarioId, "123456", "Desafio 2", "Descrição",
                LocalDate.now().plusDays(5), LocalDate.now(), 10, "Chute"));
    }

    @Test
    void testCadastrarDesafioComMetaInvalida() {
        assertThrows(ShakeItOffException.class, () -> desafioController.cadastraDesafio(usuarioId, "123456", "Desafio 3", "Descrição",
                LocalDate.now(), LocalDate.now().plusDays(5), 0,"Passe"));
    }
    
    @Test
    void testCadastrarDesafioComEstrategiaInvalida() {
    	try {
        String id = desafioController.cadastraDesafio(
        usuarioId, "123456","Desafio corrida", "canhar corrida",LocalDate.now(), LocalDate.now().plusDays(7), 30, "tenis");
    	} catch(ShakeItOffException e) {
    	assertEquals("ESTRATEGIA DE PONTUACAO INVALIDA!!", e.getMessage());
    	}
    }
    

    @Test
    void testIngressarNoDesafioComSucesso() {
        String idDesafio = desafioController.cadastraDesafio(usuarioId, "123456", "Corrida", "Descrição",
                LocalDate.now(), LocalDate.now().plusDays(5), 20, "Distancia");
        String resposta = desafioController.ingressarNoDesafio(usuarioId, "123456", idDesafio);
        assertEquals("Você está participando!", resposta);
    }

    @Test
    void testIngressarForaDoPeriodo() {
        String idDesafio = desafioController.cadastraDesafio(usuarioId, "123456", "Corrida", "Descrição", 
        		LocalDate.now().plusDays(5),LocalDate.now().plusDays(10), 20, "Tempo");
        String resposta = desafioController.ingressarNoDesafio(usuarioId, "123456", idDesafio);
        assertEquals("Não foi possível entrar no desafio.", resposta);
    }

    @Test
    void testIngressarEmDesafioInexistente() {
        assertThrows(ShakeItOffException.class, () ->
        desafioController.ingressarNoDesafio(usuarioId, "123456", "Desafio impossvel"));
    }

    @Test
    void testListarDesafios() {
        desafioController.cadastraDesafio(usuarioId, "123456", "Desafio corrida", "21K",
                LocalDate.now(),LocalDate.now().plusDays(3), 15, "tempo");
        String lista = desafioController.listarDesafios(usuarioId, "123456");
        assertTrue(lista.contains("Desafio corrida"));
    }

    @Test
    void testListarDesafiosSemDesafios() {
        DesafioController vazio = new DesafioController(usuarioController);
        assertThrows(ShakeItOffException.class, () ->
            vazio.listarDesafios(usuarioId, "123456")
        );
    }

    @Test
    void testListarDesafiosAtivos() {
        desafioController.cadastraDesafio(usuarioId, "123456","Desafio HIT", "Alta intensidade",
                LocalDate.now(),LocalDate.now().plusDays(2), 25, "tempo");
        String ativos = desafioController.listarDesafiosAtivos(usuarioId, "123456");
        assertTrue(ativos.contains("Desafio HIT"));
    }

    @Test
    void testListarDesafiosAtivosNenhum() {
        DesafioController vazio = new DesafioController(usuarioController);
        assertThrows(ShakeItOffException.class, () ->
            vazio.listarDesafiosAtivos(usuarioId, "123456")
        );
    }

    @Test
    void testGetDesafiantes() { 
    	desafioController.cadastraDesafio( usuarioId, "123456", "Desafio Teste", "Testando",
                LocalDate.now(),LocalDate.now().plusDays(1), 10,"tempo");

        Map<String, Desafio> mapa = desafioController.getDesafiantes();
        assertEquals(1, mapa.size());
        assertTrue(mapa.values().stream().anyMatch(d -> d.getTitulo().equals("Desafio Teste")));
    }
}
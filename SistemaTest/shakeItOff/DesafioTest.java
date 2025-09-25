package shakeItOff;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controllers.UsuarioController;
import model.CheckIn;
import model.Desafio;
import model.Usuario;

public class DesafioTest {

    private Usuario criador;
    private Desafio desafio;

    @BeforeEach
    void setUp() {
        criador = new Usuario("Lucas", "lucas@email.com", "Corredor", "senha123");
        criador.setId("USR1");
        desafio = new Desafio(criador, "DS1", "Desafio de Corrida", "Correr todos os dias",
                LocalDate.now(), LocalDate.now().plusDays(7), 30, "DISTANCIA");
    }

    @Test
    void testGettersBasicos() {
        assertEquals("Desafio de Corrida", desafio.getTitulo());
        assertEquals("DS1", desafio.toString().contains("[DS1]") ? "DS1" : "");
        assertEquals(LocalDate.now(), desafio.getInicio());
        assertEquals(LocalDate.now().plusDays(7), desafio.getFim());
        assertFalse(desafio.getStatus());
    }

    @Test
    void testAdicionarEVerificarParticipante() {
        Usuario u1 = new Usuario("Caio", "caio@email.com", "Atleta", "senha123");
        desafio.addParticipante(u1);

        assertTrue(desafio.verificarCompetidor(u1));
        assertEquals(1, desafio.quantidadeDeparticipante());
    }

    @Test
    void testQuantidadeParticipantesVazia() {
        assertEquals(0, desafio.quantidadeDeparticipante());
    }

    @Test
    void testVerificaSeECriador() {
        UsuarioController usuarioController = new UsuarioController();
        String idCriador = usuarioController.cadastrarUsuario("João", "joao@email.com", "Atleta", "senha123");
        Usuario criador = usuarioController.getUsuarios().get(idCriador);

        Desafio desafio = new Desafio(criador, "DSF1", "Desafio Teste", "Descrição", LocalDate.now(), LocalDate.now().plusDays(7), 5, "DISTANCIA");

        assertTrue(desafio.verificaSeECriador(criador.getId()));
        assertFalse(desafio.verificaSeECriador("OutroID"));
    }
    // --- Check-ins ---
    @Test
    void testCriarCheckInValido() {
        Usuario u1 = new Usuario("Carlos", "carlos@email.com", "Atleta", "senha123");
        desafio.addParticipante(u1);

        String hoje = LocalDate.now().atTime(10, 0)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

        String idCheckIn = desafio.criarCheckIn(u1, hoje, "Corrida", 30, "ALTA", 300, 5);

        assertNotNull(idCheckIn);
        assertEquals(1, desafio.getCheckIns().size());
    }

    @Test
    void testCriarCheckInDataErrada() {
        Usuario u1 = new Usuario("Carlos", "carlos@email.com", "Atleta", "senha123");
        desafio.addParticipante(u1);

        String ontem = LocalDate.now().minusDays(1).atTime(10, 0)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

        assertThrows(IllegalArgumentException.class, () -> {
            desafio.criarCheckIn(u1, ontem, "Corrida", 30, "ALTA", 300, 5);
        });
    }

    @Test
    void testGetCheckInsAndGetCheckins() {
        Usuario u1 = new Usuario("Carlos", "carlos@email.com", "Atleta", "senha123");
        desafio.addParticipante(u1);

        String hoje = LocalDate.now().atTime(9, 0)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        desafio.criarCheckIn(u1, hoje, "Corrida", 20, "ALTA", 200, 3);

        Map<String, CheckIn> mapa = desafio.getCheckIns();
        List<CheckIn> lista = desafio.getCheckins();

        assertEquals(1, mapa.size());
        assertEquals(1, lista.size());
    }

    @Test
    void testGetCheckInUsuarioSimples() {
        Usuario u1 = new Usuario("Carlos", "carlos@email.com", "Atleta", "senha123");
        u1.setId("USR1");             
        desafio.addParticipante(u1);

        String hoje = LocalDate.now().atTime(10, 0)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

        desafio.criarCheckIn(u1, hoje, "Caminhada", 30, null, 0, 0);

        List<CheckIn> checkinsUsuario = desafio.getCheckInUsuario(u1.getId());

        assertEquals(1, checkinsUsuario.size());
        assertEquals("Caminhada", checkinsUsuario.get(0).getAtividade());
    }

    @Test
    void testCalcularRankingSimples() {
    	
        Usuario u1 = new Usuario("Carlos", "carlos@email.com", "Atleta", "senha123");
        u1.setId("USR1"); 

        Desafio desafio = new Desafio(u1, "DSF1", "Corrida Matinal", "Desafio de corrida", 
                                      LocalDate.now(), LocalDate.now().plusDays(1), 5, "DISTANCIA");

        desafio.addParticipante(u1);

        String hoje = LocalDate.now().atTime(7, 0)
                           .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        desafio.criarCheckIn(u1, hoje, "Corrida", 40, null, 0, 0); // intensidade null para simplificar
       
        String resultado = desafio.calcularRanking();

        assertEquals("Ranking calculado.", resultado);
    }

    @Test
    void testExibirRankingTopN() {

        Usuario u1 = new Usuario("Carlos", "carlos@email.com", "Atleta", "senha123");
        u1.setId("USR1"); // ESSENCIAL

        Desafio desafio = new Desafio(u1, "DSF1", "Corrida Matinal", "Desafio de corrida",
                                      LocalDate.now(), LocalDate.now().plusDays(1), 5, "DISTANCIA");

        desafio.addParticipante(u1);

        String hoje = LocalDate.now().atTime(7, 0)
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        desafio.criarCheckIn(u1, hoje, "Corrida", 40, null, 0, 0);

        desafio.calcularRanking();

        String ranking = desafio.exibirRanking(3);
        assertTrue(ranking.contains("#1"));
        assertTrue(ranking.contains("Carlos"));
    }
    
    @Test
    void testFinalizarDesafio() {
        assertFalse(desafio.getStatus());

        desafio.finalizar();

        assertTrue(desafio.getStatus());
    }

    @Test
    void testToStringContemInformacoesBasicas() {
        String texto = desafio.toString();
        assertTrue(texto.contains("Desafio de Corrida"));
        assertTrue(texto.contains("criado por: " + criador.getNome()));
        assertTrue(texto.contains("Meta diária mínima"));
    }
}
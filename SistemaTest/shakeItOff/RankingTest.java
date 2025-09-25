package shakeItOff;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.EstrategiaPontuacao;
import model.ParticipanteRanking;
import model.Ranking;
import model.TempoEstrategiaPontuacao;

class RankingTest {
	private Ranking ranking; 
	private ParticipanteRanking participante; 
	private ParticipanteRanking participante2; 
	private EstrategiaPontuacao estrategia; 
	
	
	

	@BeforeEach
	void setUp()  {
		this.ranking = new Ranking(); 
		this.participante = new ParticipanteRanking("USR1", "Lucas"); 
		this.participante2 = new ParticipanteRanking("USR2", "Carlos");
		this.participante.adicionarCheckin(3, 10, "ALTA", LocalDateTime.now());
		this.participante.adicionarCheckin(3, 10, "MODERADA", LocalDateTime.now());
		this.ranking.adicionarParticipante(participante);
		this.ranking.adicionarParticipante(participante2);
		this.estrategia = new TempoEstrategiaPontuacao(); 
		
	}

	@Test
	void testCalcularRanking() {
		assertEquals("Ranking calculado.",this.ranking.calcularRanking(estrategia)); 
		
		
	}
	@Test
	void TestCalcularRankingJaCalculado() {
		this.ranking.calcularRanking(estrategia);
		this.ranking.finalizarRanking();
		assertEquals("Ranking já calculado.",this.ranking.calcularRanking(estrategia)); 
		
	}

}

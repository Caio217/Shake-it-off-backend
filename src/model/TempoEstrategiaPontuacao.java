package model;

public class TempoEstrategiaPontuacao implements EstrategiaPontuacao {

	@Override
	public int calcularPontos(ParticipanteRanking participante) {
		return participante.getTempoTotal();
	}

}

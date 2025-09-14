package model;

public class FrequenciaEstrategiaPontuacao implements EstrategiaPontuacao {

	@Override
	public int calcularPontos(ParticipanteRanking participante) {
		return participante.getCheckins();
	}

}

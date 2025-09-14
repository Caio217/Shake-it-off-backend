package model;

public class DistanciaEstrategiaPontuacao implements EstrategiaPontuacao {

	@Override
	public int calcularPontos(ParticipanteRanking participante) {
		return participante.getDistanciaTotal();
	}

}

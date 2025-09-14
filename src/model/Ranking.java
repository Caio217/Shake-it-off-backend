package model;

import java.util.*;
import java.util.stream.Collectors;

public class Ranking {
	private List<ParticipanteRanking> participantes;
	private boolean calculado;

	public Ranking() {
		this.participantes = new ArrayList<>();
		this.calculado = false;
	}

	public void adicionarParticipante(ParticipanteRanking participante) {
		participantes.add(participante);
	}

	public String calcularRanking(EstrategiaPontuacao estrategia) {
		if (calculado)
			return "Ranking já calculado.";
		Collections.sort(participantes);
		calculado = true;
		return "Ranking calculado.";
	}

	public boolean isCalculado() {
		return calculado;
	}
}

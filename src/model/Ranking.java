package model;

import java.util.*;

public class Ranking {
    private List<ParticipanteRanking> participantes;
    private List<ParticipanteRanking> rankingFinal;
    private boolean calculado;

    public Ranking() {
        this.participantes = new ArrayList<>();
        this.rankingFinal = new ArrayList<>();
        this.calculado = false;
    }

    public void adicionarParticipante(ParticipanteRanking participante) {
        if (calculado) {
            throw new IllegalStateException("Não é possível adicionar participantes após o cálculo do ranking.");
        }
        participantes.add(participante);
    }

    /**
     * Calcula o ranking na hora que o usuário ou o sistema pedir.
     * Se já tiver sido calculado (desafio finalizado), não recalcula.
     */
    public String calcularRanking(EstrategiaPontuacao estrategia) {
        if (calculado) {
            return "Ranking já calculado.";
        }

        // aplica a estratégia de pontuação (caso seja necessário)
        for (ParticipanteRanking p : participantes) {
            estrategia.calcularPontos(p);
        }

        // ordena usando compareTo
        Collections.sort(participantes);

        // congela o ranking
        rankingFinal = new ArrayList<>(participantes);
        calculado = true;

        return "Ranking calculado.";
    }

    public boolean isCalculado() {
        return calculado;
    }

    /**
     * Fornece o ranking final (só se já tiver sido calculado).
     */
    public List<ParticipanteRanking> getRankingFinal() {
        if (!calculado) {
            throw new IllegalStateException("Ranking ainda não foi calculado.");
        }
        return new ArrayList<>(rankingFinal);
    }
}

package model;

import java.util.*;

import exception.ShakeItOffException;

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
        participantes.add(participante);
    }

    
    public String calcularRanking(EstrategiaPontuacao estrategia) {
        if (calculado) {
            return "Ranking já calculado.";
        }

     
        for (ParticipanteRanking p : participantes) {
            int pontos = estrategia.calcularPontos(p);
            p.setPontos(pontos);
        }

       
        Collections.sort(participantes);

       
        rankingFinal = new ArrayList<>(participantes);

        return "Ranking calculado.";
    }
    
    public void finalizarRanking() {
    	calculado = true;
    }
    public boolean isCalculado() {
        return calculado;
    }
    public List<ParticipanteRanking> getParticipantesInternos() {
        return participantes;
    }

    
    public List<ParticipanteRanking> getRankingFinal() {
    	return new ArrayList<>(rankingFinal);
    }
    
}

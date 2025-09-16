package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import model.Desafio;

public class Desafio {
	private Usuario proprietario;
	private String titulo;
	private String descricao;
	private LocalDate inicio;
	private LocalDate fim;
	private String estrategiaPontuacao;
	private int metaDiaria;
	private List<Usuario> competidores;
	private boolean status;
	private String idDesafio;
	private Ranking ranking;

	public Desafio(Usuario proprietario, String idDesafio, String titulo, String descricao, LocalDate inicio,
			LocalDate fim, int metaDiaria, String estrategiaPontuacao) {
		this.proprietario = proprietario;
		this.idDesafio = idDesafio;
		this.titulo = titulo;
		this.descricao = descricao;
		this.inicio = inicio;
		this.fim = fim;
		this.estrategiaPontuacao = estrategiaPontuacao;
		this.metaDiaria = metaDiaria;
		this.competidores = new ArrayList<>();
		this.status = false;
		ranking = new Ranking();
	}

	public LocalDate getInicio() {
		return inicio;
	}

	public String getTitulo() {
		return titulo;
	}

	public LocalDate getFim() {
		return fim;
	}

	public List<Usuario> getCompetodores() {
		return competidores;
	}

	public void addParticipante(Usuario usuario) {
		this.competidores.add(usuario);
		ParticipanteRanking participante = new ParticipanteRanking(usuario.getId(), usuario.getNome());
		ranking.adicionarParticipante(participante);
	}

	public int quantidadeDeparticipante() {
		if (this.competidores.size() == 0) {
			return 0;
		}
		return this.competidores.size();
	}

	public boolean verificaSeECriador(String id) {
		if (proprietario.getId().equals(id)) {
			return true;
		}
		return false;
	}

	public boolean getStatus() {
		return status;
	}

	public String calcularRanking(Collection<CheckIn> todosCheckins) {
		if (ranking.isCalculado()) {
			return "Ranking já calculado.";
		}
		List<CheckIn> checkinsDesafio = new ArrayList<>();
		for (CheckIn c : todosCheckins) {
			if (c.getIdDesafio().equals(this.idDesafio)) {
				checkinsDesafio.add(c);
			}
		}

		List<ParticipanteRanking> participantesRanking = ranking.getRankingFinal();
		for (ParticipanteRanking p : participantesRanking) {
			for (CheckIn c : checkinsDesafio) {
				if (c.getIdUsuario().equals(p.getIdUsuario())) {
					DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
					LocalDateTime data = LocalDateTime.parse(c.getDataHora(), formatter);
					p.adicionarCheckin(c.getDistancia(), c.getDuracaoMin(), c.getIntensidade(), data);
				}
			}
		}

		EstrategiaPontuacao estrategia;
		if ("DISTANCIA".equalsIgnoreCase(estrategiaPontuacao)) {
			estrategia = new DistanciaEstrategiaPontuacao();
		} else if ("TEMPO".equalsIgnoreCase(estrategiaPontuacao)) {
			estrategia = new TempoEstrategiaPontuacao();
		} else {
			estrategia = new FrequenciaEstrategiaPontuacao();
		}

		return ranking.calcularRanking(estrategia);
	}

	public void finalizar(Collection<CheckIn> todosCheckins) {
		if (!status) {
			calcularRanking(todosCheckins);
			ranking.finalizarRanking();
			status = true;
		}
	}

	@Override
	public String toString() {
		StringBuilder novo = new StringBuilder();
		if (this.status) {
			novo.append("[FINALIZADO]");
		}
		novo.append("[");
		novo.append(this.idDesafio);
		novo.append("] ");
		novo.append(this.titulo);
		novo.append("(");
		novo.append(this.inicio);
		novo.append(" a ");
		novo.append(this.fim);
		novo.append("), ");
		novo.append("criado por: ");
		novo.append(this.proprietario.getNome());
		novo.append("\n");
		novo.append(this.descricao);
		novo.append("\n");
		novo.append("Meta diária mínima: ");
		novo.append(this.metaDiaria);
		novo.append("; Pontuação por: ");
		novo.append(this.estrategiaPontuacao);

		return novo.toString();
	}
	public String  exibirRanking(int topN) {
	    	if (this.ranking.getRankingFinal().size() < topN) {
        	topN = this.ranking.getRankingFinal().size();
	    	}
	    	StringBuilder out = new StringBuilder(); 
	    	for(int i = 0 ; i < topN ; i++) {
	    		out.append("#"); 
	    		out.append(i + 1); 
	    		out.append(this.ranking.getRankingFinal().get(i).toString()); 
	    		out.append("\n"); 
	    	}
	    	return out.toString() ;
		}
}

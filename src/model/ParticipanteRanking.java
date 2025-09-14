package model;

import java.time.LocalDateTime;

public class ParticipanteRanking implements Comparable<ParticipanteRanking> {

	private String idUsuario;
	private String nome;
	private int pontos;
	private int checkins;
	private int distanciaTotal;
	private int tempoTotal;
	private LocalDateTime dataPrimeiroCheckin;

	public ParticipanteRanking(String idUsuario, String nome, LocalDateTime dataPrimeiroCheckin) {
		this.idUsuario = idUsuario;
		this.nome = nome;
		this.dataPrimeiroCheckin = dataPrimeiroCheckin;
		this.pontos = 0;
		this.checkins = 0;
		this.distanciaTotal = 0;
		this.tempoTotal = 0;
	}

	public void adicionarCheckin(int distancia, int tempo, String intensidade) {
		checkins++;
		tempoTotal += tempo;
		distanciaTotal += distancia;

		double bonus = switch (intensidade.toUpperCase()) {
		case "ALTA" -> 1.2;
		case "MODERADA" -> 1.1;
		default -> 1.0;
		};
		pontos += (int) (tempo * bonus);
	}

	// Getters
	public String getIdUsuario() {
		return idUsuario;
	}

	public String getNome() {
		return nome;
	}

	public int getPontos() {
		return pontos;
	}

	public int getCheckins() {
		return checkins;
	}

	public int getDistanciaTotal() {
		return distanciaTotal;
	}

	public int getTempoTotal() {
		return tempoTotal;
	}

	public LocalDateTime getDataPrimeiroCheckin() {
		return dataPrimeiroCheckin;
	}

	@Override
	public String toString() {
		return idUsuario + " " + nome + " - " + pontos;
	}

	@Override
	public int compareTo(ParticipanteRanking o) {
		int pontos = Integer.compare(o.pontos, this.pontos);
		if (pontos == 0) {
			int checkin = Integer.compare(o.checkins, this.checkins);
			if (checkin == 0) {
				return this.dataPrimeiroCheckin.compareTo(o.dataPrimeiroCheckin);
			}
			return checkin;
		}
		return pontos;
	}

}

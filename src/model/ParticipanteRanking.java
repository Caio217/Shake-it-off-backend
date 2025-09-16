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

	public ParticipanteRanking(String idUsuario, String nome) {
		this.idUsuario = idUsuario;
		this.nome = nome;
		this.checkins = 0;
		this.distanciaTotal = 0;
		this.tempoTotal = 0;
		this.pontos = 0;
		this.dataPrimeiroCheckin = null;
	}

	public void adicionarCheckin(int distancia, int tempo, String intensidade, LocalDateTime dataCheckin) {
	    checkins++;
	    distanciaTotal += distancia;

	    double tempoComBonus;
	    if (intensidade.equalsIgnoreCase("ALTA")) {
	        tempoComBonus = tempo * 1.2;
	    } else if (intensidade.equalsIgnoreCase("MODERADA")) {
	        tempoComBonus = tempo * 1.1;
	    } else {
	        tempoComBonus = tempo;
	    }

	    tempoTotal += (int) Math.round(tempoComBonus);

	    if (dataPrimeiroCheckin == null) {
	        dataPrimeiroCheckin = dataCheckin;
	    }
	}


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

	public void setPontos(int pontos) {
		this.pontos = pontos;
	}

	public void resetCheckins() {
	    this.checkins = 0;
	    this.distanciaTotal = 0;
	    this.tempoTotal = 0;
	    this.dataPrimeiroCheckin = null;
	}

	@Override
	public String toString() {
		return idUsuario + " " + nome + " - " + pontos + " pts";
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

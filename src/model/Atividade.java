package model;

import java.time.LocalDate;

public class Atividade implements Comparable<Atividade> {
	private String nomeDoDesafio;
	private String detalheCheckIn;
	private LocalDate data;

	public Atividade(String nomeDoDesafio, String detalheCheckIn, LocalDate data) {
		this.nomeDoDesafio = nomeDoDesafio;
		this.detalheCheckIn = detalheCheckIn;
		this.data = data;
	}

	@Override
	public int compareTo(Atividade outro) {
		return this.data.compareTo(outro.data);
	}

	@Override
	public String toString() {
		StringBuilder out = new StringBuilder(); 
		out.append(this.data); 
		out.append(" "); 
		out.append(this.nomeDoDesafio); 
		return nomeDoDesafio + ", detalheCheckIn=" + detalheCheckIn + ", data=" + data
				+ "]";
	}
	

}

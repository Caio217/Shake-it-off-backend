package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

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
		int comparacao = this.nomeDoDesafio.compareTo(outro.nomeDoDesafio); 
		if (comparacao != 0 ) {
			return comparacao; 
		}
		return this.data.compareTo(outro.data);
	}

	@Override
	public String toString() {
		DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		StringBuilder out = new StringBuilder(); 
		out.append(formatoData.format(data)); 
		out.append(" "); 
		out.append(this.nomeDoDesafio); 
		out.append(" ");
		out.append(this.detalheCheckIn);
		return out.toString();
	}
	

}

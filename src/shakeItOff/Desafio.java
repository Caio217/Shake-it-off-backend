package shakeItOff;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import shakeItOff.Desafio;


public class Desafio {
	private String proprietario; 
	private String titulo; 
	private String descricao; 
	private LocalDate inicio; 
	private LocalDate fim; 
	private String estrategiaPontuacao;
	private int metaDiaria;
	private List<Usuario> Competodores; 
	private boolean status; 
	private String idDesafio; 
	
	public Desafio(String idUsuario, String idDesafio, String titulo, String descricao, LocalDate inicio, LocalDate fim, int metaDiaria ,
			String estrategiaPontuacao) {
		this.proprietario = idUsuario;
		this.idDesafio = idDesafio; 
		this.titulo = titulo;
		this.descricao = descricao;
		this.inicio = inicio;
		this.fim = fim;
		this.estrategiaPontuacao = estrategiaPontuacao;
		this.metaDiaria = metaDiaria; 
		this.Competodores = new ArrayList<>();
		this.status = false; 
	}

	
	public boolean mudarStatus() {
		this.status = true; 
		return this.status; 
		
	}

	@Override
	public String toString() {
		StringBuilder novo = new StringBuilder();
		if(this.status) {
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
		novo.append(this.proprietario);
		novo.append("\n");
		novo.append(this.descricao);
		novo.append("\n");
		novo.append("Meta diária mínima: ");
		novo.append(this.metaDiaria);
		novo.append("; Pontuação por: "); 
		novo.append(this.estrategiaPontuacao);

		return  novo.toString();
	} 
	

}


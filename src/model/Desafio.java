package model;

import java.time.LocalDate;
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
	
	public Desafio(Usuario proprietario, String idDesafio, String titulo, String descricao, LocalDate inicio, LocalDate fim, int metaDiaria ,
			String estrategiaPontuacao) {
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
	}

	
	public boolean mudarStatus() {
		this.status = true; 
		return this.status; 
		
	}
	public int quantidadeDeparticipante() {
		if (this.competidores.size() == 0 ) {
			return 0 ;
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
	

}


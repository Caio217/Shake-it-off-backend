package controllers;

import java.time.LocalDate;
import java.util.*;

import exception.ShakeItOffException;
import model.Desafio;
import model.Usuario;

public class DesafioController {
	private UsuarioController autenticacao;
	private Map<String, Desafio> Desafiantes = new HashMap<>();

	public DesafioController(UsuarioController autenticacao) {
		this.autenticacao = autenticacao;
	}

	public String cadastraDesafio(String idUsuario, String senha, String titulo, String descricao, LocalDate inicio,
			LocalDate fim, int metaDiariaMin, String estrategiaPontuacao) {

		if (idUsuario == null || idUsuario.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
			throw new ShakeItOffException("Nao pode adicionar vazio!");

		}
		if (metaDiariaMin <= 0) {
			throw new ShakeItOffException("Meta não existe!!");

		}
		if (inicio.isAfter(fim)) {
			throw new ShakeItOffException("Data inicial não pode ser depois da data final!");
		}

		if (estrategiaPontuacao.toUpperCase().equals("FREQUENCIA")
				|| estrategiaPontuacao.toUpperCase().equals("DISTANCIA")
				|| estrategiaPontuacao.toUpperCase().equals("TEMPO")) {

			Usuario usuario = this.autenticacao.buscarUsuarioAutenticado(idUsuario, senha);
			String idDesafio = "";

			if (this.Desafiantes.size() == 0) {
				idDesafio += "DSF1";
			} else {
				idDesafio += "DSF" + (this.Desafiantes.size() + 1);
			}

			Desafio desafio = new Desafio(usuario.getNome(), idDesafio, titulo, descricao, inicio, fim, metaDiariaMin,
					estrategiaPontuacao);
			this.Desafiantes.put(idDesafio, desafio);
			return idDesafio;
		} else {
			throw new ShakeItOffException("ESTRATEGIA DE PONTUACAO INVALIDA!!");
		}

	}

	public String ingressarNoDesafio(String idUsuario, String senha, String idDesafio) {

		Usuario usuario = this.autenticacao.buscarUsuarioAutenticado(idUsuario, senha);

		Desafio novoDesafio = this.Desafiantes.get(idDesafio);

		if (novoDesafio == null) {
			throw new ShakeItOffException("Desafio não existe!");
		}
		LocalDate hoje = LocalDate.now();
		if (hoje.isBefore(novoDesafio.getInicio()) || hoje.isAfter(novoDesafio.getFim())) {
			return "Não foi possível entrar no desafio.";

		}
		novoDesafio.addParticipante(usuario);
		return "Você está participando!";

	}

	public String listarDesafios(String idUsuario, String senha) {
		this.autenticacao.buscarUsuarioAutenticado(idUsuario, senha);

		StringBuilder lista = new StringBuilder();

		if (this.Desafiantes.size() == 0) {
			throw new ShakeItOffException("Não tem nenhum Desafio");
		}
		for (Desafio i : this.Desafiantes.values()) {
			lista.append(i.toString());
			lista.append("\nParticipantes: ");
			lista.append(i.quantidadeDeparticipante());
			lista.append("\n");
		}
		return lista.toString();
	}

	public String listarDesafiosAtivos(String idUsuario, String senha) {
		this.autenticacao.buscarUsuarioAutenticado(idUsuario, senha);
		LocalDate hoje = LocalDate.now();
		StringBuilder lista = new StringBuilder();

		if (this.Desafiantes.size() == 0) {
			throw new ShakeItOffException("Não tem nenhum Desafio");
		}

		for (Desafio i : this.Desafiantes.values()) {
			if (!(hoje.isBefore(i.getInicio()) && hoje.isAfter(i.getFim()))) {
				lista.append(i.toString());
				lista.append("\nParticipantes: ");
				lista.append(i.quantidadeDeparticipante());
				lista.append("\n");
			}
		}
		return lista.toString();
	}

	public Map<String, Desafio> getDesafiantes() {
		return Desafiantes;
	}

}

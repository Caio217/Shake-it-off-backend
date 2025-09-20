package controllers;

import java.time.LocalDate;

//import shakeItOff.control;

public class ControllerPrincipal {
	private UsuarioController userService;
	private DesafioController defController;

	public ControllerPrincipal() {
		userService = new UsuarioController();
		this.defController = new DesafioController(userService);
	}

	public String registrarUsuario(String nome, String email, String bio, String senha) {

		return userService.cadastrarUsuario(nome, email, bio, senha);
	}

	public String editarPerfil(String idUsuario, String senha, String novaSenha, String novoNome, String novoEmail,
			String novaBio) {

		return userService.editarPerfil(idUsuario, senha, novaSenha, novoNome, novoEmail, novaBio);
	}

	public String listarUsuarios(String idUsuario, String senha) {

		return userService.listarUsuarios(idUsuario, senha);
	}

	public String criarDesafio(String idUsuario, String senha, String titulo, String descricao, LocalDate inicio,
			LocalDate fim, int metaDicadastraDesafioariaMin, String estrategiaPontuacao) {
		return this.defController.cadastraDesafio(idUsuario, senha, titulo, descricao, inicio, fim,
				metaDicadastraDesafioariaMin, estrategiaPontuacao);
	}

	public String ingressarNoDesafio(String idUsuario, String senha, String idDesafio) {
		return this.defController.ingressarNoDesafio(idUsuario, senha, idDesafio);
	}

	public String listarDesafios(String idUsuario, String senha) {

		return this.defController.listarDesafios(idUsuario, senha);
	}

	public String listarDesafiosAtivos(String idUsuario, String senha) {
		return this.defController.listarDesafiosAtivos(idUsuario, senha);
	}

	public String registrarCheckin(String idUsuario, String senha, String idDesafio, String dataHora, String atividade,
			int duracaoMin, String intensidade, int calorias, int distancia) {
		return defController.registrarCheckIn(idUsuario, senha, idDesafio, dataHora, atividade, duracaoMin, intensidade,
				calorias, distancia);
	}

	public String listarCheckinsDoDesafio(String idUsuario, String senha, String idDesafio) {
		return defController.listarCheckinsDesafio(idUsuario, senha, idDesafio);
	}

	public String listarCheckinsDoUsuario(String idUsuario, String senha, String idUsuarioList) {
		return defController.listarCheckinsUsuario(idUsuario, senha, idUsuarioList);
	}

	public String finalizarDesafio(String idUsuario, String senha, String idDesafio) {
		return defController.FinalizarDesafio(idUsuario, senha, idDesafio);
	}
	
	public String calcularRankingDesafio(String idUsuario, String senha, String idDesafio) {
		return defController.calcularRankingUsuario(idUsuario, senha, idDesafio);
	}
	public String visualizarRankingDesafio(String idUsuario, String senha, String idDesafio, int topN) {
		return this.defController.visualizarRankingDesafio(idUsuario, senha, idDesafio, topN);
	}
	public String gerarRelatorioAtividades(String idUsuario, String senha, LocalDate inicio, LocalDate fim) {
		return this.defController.gerarRelatorioAtividades(idUsuario, senha, inicio, fim);
	}
	public String curtirCheckin(String idUsuario, String senha, String idDesafio, String idCheckin) {
		return defController.curtirCheckin(idUsuario, senha, idDesafio, idCheckin);
	}
	public String comentarCheckin(String idUsuario, String senha, String idDesafio, String idCheckin,
			String comentario) {
		return defController.comentarCheckin(idUsuario, senha, idDesafio, idCheckin, comentario);
	}
}

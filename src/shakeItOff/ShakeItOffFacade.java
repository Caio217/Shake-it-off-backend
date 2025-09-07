package shakeItOff;

import java.time.LocalDate;
import java.time.LocalDateTime;

import controllers.*;

public class ShakeItOffFacade {
	private UsuarioController userService;
	private CheckInController checkin;
	private DesafioController defController; 

	// Construtor
	public ShakeItOffFacade() {
		userService = new UsuarioController();
		this.defController = new DesafioController(userService); 
		checkin = new CheckInController(userService, defController);
	}

	// -------------------------------
	// Gestão de Usuários
	// -------------------------------
	public String registrarUsuario(String nome, String email, String bio, String senha) {

		return userService.cadastrarUsuario(nome, email, senha, bio);
	}

	public String editarPerfil(String idUsuario, String senha, String novaSenha, String novoNome, String novoEmail,
			String novaBio) {

		return userService.editarPerfil(idUsuario, senha, novaSenha, novoNome, novoEmail, novaBio);
	}

	public String listarUsuarios(String idUsuario, String senha) {

		return userService.listarUsuarios(idUsuario, senha);
	}

	// -------------------------------
	// Gestão de Desafios
	// -------------------------------
	public String criarDesafio(String idUsuario, String senha, String titulo, String descricao, LocalDate inicio,
			LocalDate fim, int metaDicadastraDesafioariaMin, String estrategiaPontuacao) {
		return this.defController.cadastraDesafio(idUsuario, senha, titulo, descricao, inicio, fim, metaDicadastraDesafioariaMin,
				estrategiaPontuacao);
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

	// -------------------------------
	// Registro de Check-ins
	// -------------------------------
	public String registrarCheckin(String idUsuario, String senha, String idDesafio, LocalDateTime dataHora,
			String atividade, int duracaoMin, String intensidade, int calorias, int distancia) {
		return checkin.registrarCheckIn(idUsuario, senha, idDesafio, dataHora, atividade, duracaoMin, intensidade,
				calorias, distancia);
	}

	public String listarCheckinsDoDesafio(String idUsuario, String senha, String idDesafio) {
		return checkin.listarCheckinsDesafio(idUsuario, senha, idDesafio);
	}

	public String listarCheckinsDoUsuario(String idUsuario, String senha, String idUsuarioList) {
		return checkin.listarCheckinsUsuario(idUsuario, senha, idUsuarioList);
	}

	// -------------------------------
	// Ranking e Relatórios
	// -------------------------------
	public String finalizarDesafio(String idUsuario, String senha, String idDesafio) {
		// TODO: implementar US10
		return null;
	}

	public void calcularRankingDesafio(String idUsuario, String senha, String idDesafio) {
		// TODO: implementar US11
	}

	public String visualizarRankingDesafio(String idUsuario, String senha, String idDesafio, int topN) {
		// TODO: implementar US12
		return null;
	}

	public String gerarRelatorioAtividades(String idUsuario, String senha, LocalDate inicio, LocalDate fim) {
		// TODO: implementar US13
		return null;
	}

	// -------------------------------
	// Interações Sociais
	// -------------------------------
	public void curtirCheckin(String idUsuario, String senha, String idDesafio, String idCheckin) {
		// TODO: implementar US14
	}

	public String comentarCheckin(String idUsuario, String senha, String idDesafio, String idCheckin,
			String comentario) {
		// TODO: implementar US15
		return null;
	}
}

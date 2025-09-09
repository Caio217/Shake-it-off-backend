package controllers;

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
	
	public String registrarCheckin(String idUsuario, String senha, String idDesafio, String dataHora,
			String atividade, int duracaoMin, String intensidade, int calorias, int distancia) {
		return defController.registrarCheckIn(idUsuario, senha, idDesafio, dataHora, atividade, duracaoMin, intensidade,
				calorias, distancia);
	}

	public String listarCheckinsDoDesafio(String idUsuario, String senha, String idDesafio) {
		return defController.listarCheckinsDesafio(idUsuario, senha, idDesafio);
	}

	public String listarCheckinsDoUsuario(String idUsuario, String senha, String idUsuarioList) {
		return defController.listarCheckinsUsuario(idUsuario, senha, idUsuarioList);
	}
}

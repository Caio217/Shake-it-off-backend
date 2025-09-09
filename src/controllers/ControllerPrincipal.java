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
}

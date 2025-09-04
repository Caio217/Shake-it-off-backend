package controllers;

import services.UsuarioService;

public class UsuarioController {

	private UsuarioService usuarioService;

	public UsuarioController() {
		this.usuarioService = new UsuarioService();
	}

	public String cadastrarUsuario(String nome, String email, String senha, String bio) {
		return usuarioService.cadastrarUsuario(nome, email, senha, bio);
	}

	public String editarPerfil(String id, String senha, String novaSenha, String novoNome, String novoEmail,
			String novaBio) {
		return usuarioService.editarPerfil(id, senha, novaSenha, novoNome, novoEmail, novaBio);
	}

	public String listarUsuarios(String id, String senha) {
		return usuarioService.listarUsuarios(id, senha);
	}

}

package shakeItOff;

import java.util.*;

public class SistemaShakeItOff {
	private Map<String, Usuario> usuarios;

	public SistemaShakeItOff() {
		usuarios = new HashMap<>();
	}

	public String cadastrarUsuario(String nome, String email, String senha, String biografia) {
		if (nome == null || nome.trim().isEmpty() || email == null || email.trim().isEmpty() || senha == null
				|| senha.trim().isEmpty() || biografia == null || biografia.trim().isEmpty()) {
			throw new ShakeItOffException("Nao pode adicionar vazio!");
		} else if (senha.length() <= 5) {
			throw new ShakeItOffException("Senha precisa ter pelo menos seis caracteres!");
		}
		Usuario usuario = new Usuario(nome, email, senha, biografia);
		if (usuarios.containsValue(usuario)) {
			return "Não foi possível atualizar o perfil: email já cadastrado.";
		}
		if (usuarios.size() == 0) {
			String id = "USR1";
			usuarios.put("USR1", usuario);
			return id;
		} else {
			String id = "USR" + (usuarios.size() + 1);
			usuarios.put(id, usuario);
			return id;
		}
	}

	public String editarPerfil(String id, String senha, String novaSenha, String novoNome, String novoEmail,
			String novaBio) {
		if (id == null || id.trim().isEmpty() || senha == null || senha.trim().isEmpty() || novaSenha == null
				|| novaSenha.trim().isEmpty() || novoEmail == null || novoEmail.trim().isEmpty() || novaBio == null
				|| novaBio.trim().isEmpty()) {
			throw new ShakeItOffException("Nao pode adicionar vazio!");
		}
		if (!verificarSeUsuarioExiste(id)) {
			throw new ShakeItOffException("Usuario");
		}

		Usuario usuario = usuarios.get(id);
		if (usuarios.containsValue(usuario)) {
			return "Email já cadastrado.";
		}
		autenticacaoDeUsuario(id, senha);
		usuario.editarPerfil(novoNome, novoEmail, novaSenha, novaBio);
		return "Perfil atualizado";
	}

	public String listarUsuarios(String id, String senha) {
		if (!verificarSeUsuarioExiste(id)) {
			return "Usuario nao existe";
		}
		autenticacaoDeUsuario(id, senha);
		String saida = "";
		for (Usuario usuario : usuarios.values()) {
			saida += usuario.toString() + "\n";
		}
		return saida;
	}

	private boolean autenticacaoDeUsuario(String id, String senha) {
		if (!verificarSeUsuarioExiste(id) || !usuarios.get(id).verificarSenha(senha)) {
			throw new ShakeItOffException("Falha na autenticação");
		}
		return true;
	}

	private boolean verificarSeUsuarioExiste(String id) {
		return usuarios.containsKey(id);
	}
}
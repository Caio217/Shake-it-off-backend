package controllers;

import java.util.*;
import exception.ShakeItOffException;
import model.Usuario;

public class UsuarioController {

	private Map<String, Usuario> usuarios = new HashMap<>();

	public UsuarioController() {}

	public String cadastrarUsuario(String nome, String email, String bio, String senha) {
		validarCampos(nome, email, senha, bio);

		Usuario novo = new Usuario(nome, email, bio,senha);
		if (usuarios.containsValue(novo)) {
			return "Email já cadastrado.";
		}

		String id = "USR" + (usuarios.size() + 1);
		novo.setId(id);
		usuarios.put(id, novo);
		return id;
	} 

	public String editarPerfil(String id, String senha, String novaSenha, String novoNome, String novoEmail,
			String novaBio) {
		validarCampos(novoNome, novoEmail, novaSenha, novaBio);
		Usuario user = buscarUsuarioAutenticado(id, senha);

		for (Usuario u : usuarios.values()) {
			if (u.getEmail().equals(novoEmail)) {
				return "Não foi possível atualizar o perfil: email já cadastrado.";
			}
		}

		user.editarPerfil(novoNome, novoEmail, novaSenha, novaBio);
		return "Perfil atualizado";
	}

	public String listarUsuarios(String id, String senha) {
		buscarUsuarioAutenticado(id, senha);
		List<Usuario> lista = new ArrayList<>(usuarios.values());
		Collections.sort(lista);
		StringBuilder sb = new StringBuilder();
		for (Usuario u : lista) {
			sb.append(u.toString()).append("\n");
		}
		return sb.toString();
	}

	private void validarCampos(String nome, String email, String senha, String bio) {
		if (nome == null || nome.trim().isEmpty() || email == null || email.trim().isEmpty() || senha == null
				|| senha.trim().isEmpty() || bio == null || bio.trim().isEmpty()) {
			throw new ShakeItOffException("Nao pode adicionar vazio!");
		}
		if (senha.length() < 6) {
			throw new ShakeItOffException("Senha precisa ter pelo menos seis caracteres!");
		}
	}

	public Usuario buscarUsuarioAutenticado(String id, String senha) {
		Usuario u = usuarios.get(id);
		if (u == null) {
			throw new ShakeItOffException("Usuario não existe");
		}
		if (!u.verificarSenha(senha)) {
			throw new ShakeItOffException("Erro de autenticação de usuário: a senha não corresponde ao Id do usuário.");
		}
		return u;
	}
	
	public Map<String, Usuario> getUsuarios(){
		return usuarios;
	}
}

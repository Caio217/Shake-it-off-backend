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
			throw new IllegalArgumentException("Nao pode adicionar vazio!");
		} else if (senha.length() <= 5) {
			throw new IllegalArgumentException("Senha precisa ter pelo menos seis caracteres!");
		}
		Usuario usuario = new Usuario(nome, email, senha, biografia);
		if (verificarSeUsuarioExiste(usuario)) {
			return "Email já cadastrado.";
		}

		if (usuarios.size() == 0) {
			String key = "USR1";
			usuarios.put("USR1", usuario);
			return key;
		} else {
			String key = "USR" + (usuarios.size() + 1);
			usuarios.put(key, usuario);
			return key;
		}
	}

	private boolean verificarSeUsuarioExiste(Usuario usuario) {
		return usuarios.containsValue(usuario);
	}
}
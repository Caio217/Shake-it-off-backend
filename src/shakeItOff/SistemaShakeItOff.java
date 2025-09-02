package shakeItOff;

import java.util.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class SistemaShakeItOff {
	
	private Map<String, Usuario> usuarios;
	private Map<String, Desafio> Desafiantes; 
	private List<CheckIn> checkins;

	public SistemaShakeItOff() {
		usuarios = new HashMap<>();
		this.Desafiantes = new HashMap<>(); 
		checkins = new ArrayList<>();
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
			return "Email já cadastrado.";
		}
		
		if (usuarios.size() == 0) {
			String id = "USR1";
			usuario.setId(id);
			usuarios.put("USR1", usuario);
			return id;
		} else {
			String id = "USR" + (usuarios.size() + 1);
			usuario.setId(id);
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
			throw new ShakeItOffException("Usuario não encontrado");
		}

		for (Usuario usuario : usuarios.values()) {
			if (usuario.getEmail().equals(novoEmail)) {
				return "Não foi possível atualizar o perfil: email já cadastrado.";
			}
		}

		autenticacaoDeUsuario(id, senha);
		Usuario user = usuarios.get(id);
		user.editarPerfil(novoNome, novoEmail, novaSenha, novaBio);
		return "Perfil atualizado";
	}

	public String listarUsuarios(String id, String senha) {
		
		if (id == null || id.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
			throw new ShakeItOffException("Nao pode adicionar vazio!");
		}
		if (!verificarSeUsuarioExiste(id)) {
			return "Usuario nao existe";
		}
		autenticacaoDeUsuario(id, senha);
		List<Usuario> lista = new ArrayList<>(usuarios.values());
		Collections.sort(lista);
		StringBuilder sb = new StringBuilder();
		for (Usuario usuario: lista) {
			sb.append(usuario.toString()).append("\n");
		}
		return sb.toString();
	}
	public String cadastraDesafio(String idUsuario,String senha , String titulo, String descricao,LocalDate inicio, LocalDate fim , int metaDiariaMin, String estrategiaPontuacao) {
		 
		 if (idUsuario == null || idUsuario.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
			 throw new ShakeItOffException("Nao pode adicionar vazio!");
			 
		 }
		 if (metaDiariaMin <= 0 ) {
			 throw new ShakeItOffException("Meta não existe!!");
			 
		 }
		 if (inicio.isAfter(fim)) {
			 throw new ShakeItOffException("Data inicial não pode ser depois da data final!"); 
		 }
		 
		 autenticacaoDeUsuario(idUsuario, senha); 
		 String idDesafio = ""; 
		 
		 if (this.Desafiantes.size() == 0 ) {
			 idDesafio +="DSF1";
		 }else {
			 idDesafio += "DSF" + (this.Desafiantes.size() + 1); 
		 }
		 
		 Usuario novo = this.usuarios.get(idUsuario);
		 Desafio desafio = new Desafio(novo.getNome(),idDesafio, titulo, descricao, inicio, fim, metaDiariaMin, estrategiaPontuacao); 
		 this.Desafiantes.put(idDesafio, desafio); 
		 return idDesafio; 
		
		 
	 }
	public String ingressarNoDesafio(String idUsuario, String senha, String idDesafio) {
		
		autenticacaoDeUsuario(idUsuario, senha); 
		Usuario usuario = this.usuarios.get(idUsuario); 
		
		Desafio novoDesafio = this.Desafiantes.get(idDesafio); 
		
		if (novoDesafio == null) {
			throw new ShakeItOffException("Desafio não existe!"); 
		}
		LocalDate hoje = LocalDate.now(); 
		if (hoje.isBefore(novoDesafio.getInicio()) || hoje.isAfter(novoDesafio.getFim()) ) {
			return "Não foi possível entrar no desafio."; 
			
		}
		novoDesafio.addParticipante(usuario);
		return "Você está participando!"; 
		
	}
	public String listarDesafios(String idUsuario, String senha) {
		autenticacaoDeUsuario(idUsuario, senha); 
		
		StringBuilder lista = new StringBuilder();
		
		if (this.Desafiantes.size() == 0 ) {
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
		autenticacaoDeUsuario(idUsuario, senha); 
		LocalDate hoje = LocalDate.now();
		StringBuilder lista = new StringBuilder();
		
		if (this.Desafiantes.size() == 0 ) {
			throw new ShakeItOffException("Não tem nenhum Desafio");
		}
		
		for (Desafio i : this.Desafiantes.values()) {
			if (!(hoje.isBefore(i.getInicio()) || hoje.isBefore(i.getFim()))) {
				lista.append(i.toString());
				lista.append("\nParticipantes: ");
				lista.append(i.quantidadeDeparticipante());
				lista.append("\n"); 
			}
		}
		return lista.toString();
		}
	
	
	public String registrarCheckIn(String idUsuario, String senha, String idDesafio, LocalDateTime dataHora,
			String atividade, int duracaoMin, String intensidade,
			int calorias, int distancia) {
		
		if(idUsuario == null || idUsuario.trim().isEmpty() || senha == null || senha.trim().isEmpty() || idDesafio == null || idDesafio.trim().isEmpty()
			|| atividade == null || atividade.trim().isEmpty() || duracaoMin == 0 || distancia == 0){
			throw new ShakeItOffException("Não pode adicionar o vazio!");
		}
		
		autenticacaoDeUsuario(idUsuario, senha);

		Usuario usuario = usuarios.get(idUsuario);

		if (!Desafiantes.containsKey(idDesafio)) {
			throw new ShakeItOffException("Desafio não existe.");
			}

		Desafio desafio = Desafiantes.get(idDesafio);

		LocalDate hoje = LocalDate.now();
		if (hoje.isBefore(desafio.getInicio()) || hoje.isAfter(desafio.getFim())) {
			throw new ShakeItOffException("Fora do período do desafio.");
		}

		if (!dataHora.toLocalDate().equals(hoje)) {
			throw new ShakeItOffException("Check-in só pode ser hoje.");
		}

		if (!desafio.getCompetodores().contains(usuario)) {
			throw new ShakeItOffException("Usuário não participa do desafio.");
		}

		if (duracaoMin <= 0) {
			throw new ShakeItOffException("Duração deve ser positiva.");
		}

		String idCheckin = "CHK" + (checkins.size() + 1);
		
		CheckIn novoCheckin = new CheckIn(idCheckin, idDesafio, dataHora, idUsuario, usuario.getNome(), atividade,
				duracaoMin, intensidade, calorias, distancia);

		checkins.add(novoCheckin);

		return idCheckin;
	}
		
	public String listarCheckinsDesafio(String idUsuario, String senha, String idDesafio) {
	
	    autenticacaoDeUsuario(idUsuario, senha);

	    if (!Desafiantes.containsKey(idDesafio)) {
	        throw new ShakeItOffException("Desafio não encontrado.");
	    }

	    String resultado = "";
	    int encontrados = 0;

	    for (int i = 0; i < checkins.size(); i++) {
	        CheckIn check = checkins.get(i);
	        if (check.getIdDesafio().equals(idDesafio)) {
	            resultado += check.toString() + "\n";
	            encontrados++;
	        }
	    }

	    if (encontrados == 0) {
	        return "Ainda não houve registro de check-in.";
	    }

	    return resultado.trim();
	}
	
	public String listarCheckinsUsuario(String idUsuario, String senha, String idUsrList) {
		
	    autenticacaoDeUsuario(idUsuario, senha);

	    if (!usuarios.containsKey(idUsrList)) {
	        return "Usuário não participa de nenhum desafio.";
	    }

	    Usuario usr = usuarios.get(idUsrList);

	    boolean participa = false;
	    for (Desafio d : Desafiantes.values()) {
	        if (d.getCompetodores().contains(usr)) {
	            participa = true;
	            break;
	        }
	    }

	    if (!participa) {
	        return "Usuário não participa de nenhum desafio.";
	    }

	    String checkinsUsr = "";
	    int total = 0;

	    for (int i = 0; i < checkins.size(); i++) {
	        CheckIn c = checkins.get(i);
	        if (c.getIdUsuario().equals(idUsrList)) {
	        	checkinsUsr += c.toString() + "\n";
	        	checkinsUsr += "Desafio: " + Desafiantes.get(c.getIdDesafio()).getTitulo() + "\n";
	            total++;
	        }
	    }

	    if (total == 0) {
	        return "Ainda não houve registro de check-in.";
	    }

	    return checkinsUsr.trim();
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
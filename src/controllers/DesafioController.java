package controllers;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import exception.ShakeItOffException;
import model.Atividade;
import model.CheckIn;
import model.Desafio;
import model.Usuario;

public class DesafioController {
	private UsuarioController autenticacao;
	private Map<String, Desafio> desafios = new HashMap<>();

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

			if (this.desafios.size() == 0) {
				idDesafio += "DSF1";
			} else {
				idDesafio += "DSF" + (this.desafios.size() + 1);
			}

			Desafio desafio = new Desafio(usuario, idDesafio, titulo, descricao, inicio, fim, metaDiariaMin,
					estrategiaPontuacao.toUpperCase());
			this.desafios.put(idDesafio, desafio);
			atualizarTodosStatus();
			return idDesafio;
		} else {
			throw new ShakeItOffException("ESTRATEGIA DE PONTUACAO INVALIDA!!");
		}

	}


	public String ingressarNoDesafio(String idUsuario, String senha, String idDesafio) {

		Usuario usuario = this.autenticacao.buscarUsuarioAutenticado(idUsuario, senha);
		atualizarTodosStatus();

		Desafio novoDesafio = this.desafios.get(idDesafio);

		if (novoDesafio == null) {
			throw new ShakeItOffException("Desafio não existe!");
		}
		if (novoDesafio.getStatus()) {
			return "O Desafio Ja foi Finalizado!";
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
		atualizarTodosStatus();

		StringBuilder lista = new StringBuilder();

		if (this.desafios.size() == 0) {
			throw new ShakeItOffException("Não tem nenhum Desafio");
		}
		for (Desafio i : this.desafios.values()) {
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

		if (this.desafios.size() == 0) {
			throw new ShakeItOffException("Não tem nenhum Desafio");
		}
		atualizarTodosStatus();
		for (Desafio i : this.desafios.values()) {
			if (!hoje.isBefore(i.getInicio()) && !hoje.isAfter(i.getFim()) && !i.getStatus()) {
				lista.append(i.toString());
				lista.append("\nParticipantes: ");
				lista.append(i.quantidadeDeparticipante());
				lista.append("\n");
			}
		}
		return lista.toString();
	}

	public Map<String, Desafio> getDesafiantes() {
		return desafios;
	}

	public String listarCheckinsDesafio(String idUsuario, String senha, String idDesafio) {
		
		if (idUsuario == null || idUsuario.trim().isEmpty() || senha == null || senha.trim().isEmpty()
				|| idDesafio == null || idDesafio.trim().isEmpty()) {
			throw new ShakeItOffException("Não pode adicionar o vazio!");
		}

		autenticacao.buscarUsuarioAutenticado(idUsuario, senha);

		if (!desafios.containsKey(idDesafio)) {
			throw new ShakeItOffException("Desafio não encontrado.");
		}
		Desafio desafio = desafios.get(idDesafio);
		atualizarTodosStatus();
		String resultado = "";
		int encontrados = 0;
		List<CheckIn> checkins = desafio.getCheckins();
		for (CheckIn checkin : checkins) {
			resultado += checkin.toString() + "\n";
			encontrados++;
		}

		if (encontrados == 0) {
			return "Ainda não houve registro de check-in.";
		}

		return resultado.trim();
	}

	public String registrarCheckIn(String idUsuario, String senha, String idDesafio, String dataHora, String atividade,
			int duracaoMin, String intensidade, int calorias, int distancia) {

		if (idUsuario == null || idUsuario.trim().isEmpty() || senha == null || senha.trim().isEmpty()
				|| idDesafio == null || idDesafio.trim().isEmpty()) {
			throw new ShakeItOffException("Não pode adicionar o vazio!");
		}

		if (intensidade != null && !intensidade.trim().isEmpty() && !intensidade.toUpperCase().equals("LEVE")
				&& !intensidade.toUpperCase().equals("MODERADA") && !intensidade.toUpperCase().equals("ALTA")) {
			throw new ShakeItOffException("Entrada inválida!");
		}

		if (duracaoMin <= 0) {
			throw new ShakeItOffException("Duração deve ser positiva.");
		}

		if (calorias < 0) {
			throw new ShakeItOffException("Calorias não pode ser negativo.");
		}
		if (distancia < 0) {
			throw new ShakeItOffException("Distancia não pode ser negativo.");
		}

		DateTimeFormatter formatar = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String datahora = dataHora;
		LocalDateTime dataHoRa = LocalDateTime.parse(datahora, formatar);
		autenticacao.buscarUsuarioAutenticado(idUsuario, senha);

		Usuario usuario = autenticacao.getUsuarios().get(idUsuario);
		atualizarTodosStatus();
		if (!desafios.containsKey(idDesafio)) {
			throw new ShakeItOffException("Desafio não existe.");
		}

		Desafio desafio = desafios.get(idDesafio);

		LocalDate dataCheckin = dataHoRa.toLocalDate();
		LocalDate hoje = LocalDate.now();

		if (!dataHoRa.toLocalDate().equals(hoje)) {
			throw new ShakeItOffException("Check-in só pode ser hoje.");
		}

		if (dataCheckin.isBefore(desafio.getInicio()) || dataCheckin.isAfter(desafio.getFim())) {
			throw new ShakeItOffException("Fora do período do desafio.");
		}

		if (!desafio.verificarCompetidor(usuario)) {
			throw new ShakeItOffException("Usuário não participa do desafio.");
		}
		if (desafio.getStatus()) {
			return "O Desafio Ja foi Finalizado!";
		}

		return desafio.criarCheckIn(usuario, datahora, atividade, duracaoMin, intensidade, calorias, distancia);
	}

	public String listarCheckinsUsuario(String idUsuario, String senha, String idUsrList) {
		
		if (idUsuario == null || idUsuario.trim().isEmpty() || senha == null || senha.trim().isEmpty()
				|| idUsrList == null || idUsrList.trim().isEmpty()) {
			
			throw new ShakeItOffException("Não pode adicionar o vazio!");
		}
		
		autenticacao.buscarUsuarioAutenticado(idUsuario, senha);

		Usuario usr = autenticacao.getUsuarios().get(idUsrList);
		
		StringBuilder resultado = new StringBuilder();
		int totalCheckins = 0;
		int desafiosUser = 0;

		for (Desafio d : desafios.values()) {
			if (d.verificarCompetidor(usr)) {
				desafiosUser++;
				List<CheckIn> checkinsDoUsuario = d.getCheckins();
				for (CheckIn c : checkinsDoUsuario) {
					if (c.getIdUsuario().equals(idUsrList)) {
						resultado.append(c.toString()).append("\n");
						resultado.append("Desafio: ").append(d.getTitulo()).append("\n");
						totalCheckins++;
					}
				}
			}
		}
		if (desafiosUser == 0) {
			return "Usuário não participa de nenhum desafio.";
		}

		if (totalCheckins == 0) {
			return "Ainda não houve registro de check-in.";
		}

		return resultado.toString().trim();
	}

	public String FinalizarDesafio(String idUsuario, String senha, String idDesafio) {
		if (idUsuario == null || idUsuario.trim().isEmpty() || senha == null || senha.trim().isEmpty()
				|| idDesafio == null || idDesafio.trim().isEmpty()) {
			throw new ShakeItOffException("Nao pode adicionar o vazio!");
		}
		autenticacao.buscarUsuarioAutenticado(idUsuario, senha);
		if (!desafios.containsKey(idDesafio)) {
			throw new ShakeItOffException("Desafio não encontrado.");
		}
		atualizarTodosStatus();
		Desafio desafio = desafios.get(idDesafio);
		if (!desafio.verificaSeECriador(idUsuario)) {
			return "Apenas o criador pode finalizar o desafio.";
		}
		LocalDate hoje = LocalDate.now();
		if (hoje.isBefore(desafio.getInicio()) || hoje.isAfter(desafio.getFim())) {
			return "Não é possível finalizar o desafio nesse momento.";

		}
		desafio.finalizar();
		return "Desafio finalizado.";
	}

	public String calcularRankingUsuario(String idUsuario, String senha, String idDesafio) {
		if (idUsuario == null || idUsuario.trim().isEmpty() || senha == null || senha.trim().isEmpty()
				|| idDesafio == null || idDesafio.trim().isEmpty()) {
			throw new ShakeItOffException("Nao pode adicionar o vazio!");
		}
		Usuario usuario = autenticacao.buscarUsuarioAutenticado(idUsuario, senha);

		if (!desafios.containsKey(idDesafio)) {
			throw new ShakeItOffException("Desafio não encontrado.");
		}

		Desafio desafio = desafios.get(idDesafio);
		if (desafio.getStatus()) {
			return "O Desafio Ja foi Finalizado!";
		}

		if (!desafio.verificarCompetidor(usuario) && !desafio.verificaSeECriador(idUsuario)) {
			return "Deve participar do desafio para calcular ranking.";
		}

		return desafio.calcularRanking();
	}

	public String visualizarRankingDesafio(String idUsuario, String senha, String idDesafio, int topN) {

		if (idUsuario == null || idUsuario.trim().isEmpty() || senha == null || senha.trim().isEmpty()
				|| idDesafio == null || idDesafio.trim().isEmpty()) {
			throw new ShakeItOffException("Nao pode adicionar o vazio!");
		}
		if (topN < 1) {
			throw new ShakeItOffException("Não pde ser Negativo!!");

		}
		if (!desafios.containsKey(idDesafio)) {
			throw new ShakeItOffException("Desafio não encontrado.");
		}

		Desafio desafio = desafios.get(idDesafio);
		Usuario usuario = autenticacao.buscarUsuarioAutenticado(idUsuario, senha);

		if (!desafio.verificarCompetidor(usuario) && !desafio.verificaSeECriador(idUsuario)) {
			return "Deve participar do desafio para visualizar Ranking.";
		}

		if (!(desafio.getStatus())) {
			desafio.calcularRanking();
		}
		StringBuilder saida = new StringBuilder();
		saida.append(desafio.getTitulo());
		saida.append("\n");
		saida.append("--------------------\n");
		saida.append(desafio.exibirRanking(topN));

		return saida.toString().trim();

	}

	public String gerarRelatorioAtividades(String idUsuario, String senha, LocalDate inicio, LocalDate fim) {
		if (idUsuario == null || idUsuario.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
			throw new ShakeItOffException("Nao pode adicionar o vazio!");
		}
		Usuario usuario = autenticacao.buscarUsuarioAutenticado(idUsuario, senha);

		if (inicio.plusDays(90).isBefore(fim)) {
			throw new ShakeItOffException("Periodo maximo Para o relatorio é  de 90 dias. ");
		}

		if (!(fim.compareTo(inicio) >= 0)) {
			throw new IllegalArgumentException("Data fim não pode ser menor do que a data inicio.");
		}

		List<Atividade> atividades = new ArrayList<>();

		// pecorre o desafio
		for (Desafio desafio : this.desafios.values()) {
			if (desafio.verificarCompetidor(usuario)) {
				for (CheckIn c : desafio.getCheckins()) {
					DateTimeFormatter formatar = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
					String dataHoraStr = c.getDataHora();
					LocalDateTime dataHora = LocalDateTime.parse(dataHoraStr, formatar);
					LocalDate data = dataHora.toLocalDate();
					if ((data.isEqual(inicio) || data.isAfter(inicio)) && (data.isEqual(fim) || data.isBefore(fim))) {
						atividades.add(new Atividade(desafio.getTitulo(), c.getDetalherAtividade(), data));

					}
				}
			}
		}
		if (atividades.isEmpty()) {
			return "";
		}

		Collections.sort(atividades);
		DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		StringBuilder out = new StringBuilder();
		out.append("Atividades de ");
		out.append(usuario.getNome());
		out.append("(");
		out.append(formatoData.format(inicio));
		out.append(" a ");
		out.append(formatoData.format(fim));
		out.append(")");
		out.append("\n --------------------  \n");

		for (Atividade a : atividades) {
			out.append(a.toString());
			out.append("\n");
		}

		return out.toString().trim();
	}

	private void atualizarTodosStatus() {
		for (Desafio d : desafios.values()) {
			if (LocalDate.now().isAfter(d.getFim())) {
				d.finalizar();
			}
		}
	}

	public String curtirCheckin(String idUsuario, String senha, String idDesafio, String idCheckin) {

		if (idUsuario == null || idUsuario.trim().isEmpty() || senha == null || senha.trim().isEmpty()
				|| idDesafio == null || idDesafio.trim().isEmpty() || idCheckin == null || idCheckin.trim().isEmpty()) {
			throw new ShakeItOffException("Nao pode adicionar o vazio!");
		}

		Usuario usuario = autenticacao.buscarUsuarioAutenticado(idUsuario, senha);

		Desafio desafio = desafios.get(idDesafio);
		
		if(desafio == null) {
			throw new ShakeItOffException("Desafio não existe!");
		}

		if (!desafio.verificarCompetidor(usuario)) {
			return "Deve participar do desafio para curtir check in dele.";
		}

		CheckIn c = desafio.getCheckIns().get(idCheckin);
		
		if( c == null) {
			throw new ShakeItOffException("Checkin não existe!");
		}

		if (c.getUsuariosCurtiu().contains(usuario)) {
			throw new ShakeItOffException("Usuario só pode curtir uma vez um Checkin.");
		}

		c.adicionarLike();
		c.adicionarUsuarioCurtiu(usuario);
		return "Checkin curtido com sucesso!";
		
	}

	public String comentarCheckin(String idUsuario, String senha, String idDesafio, String idCheckin,
			String comentario) {
		
		if (idUsuario == null || idUsuario.trim().isEmpty() || senha == null || senha.trim().isEmpty()
				|| idDesafio == null || idDesafio.trim().isEmpty()
			|| idCheckin == null || idCheckin.trim().isEmpty()) {
			throw new ShakeItOffException("Nao pode adicionar o vazio!");
		}
		
		if (comentario == null || comentario.trim().isEmpty()) {
			return "Comentário não pode ser vazio.";
		}

		Usuario usuario = autenticacao.buscarUsuarioAutenticado(idUsuario, senha);
	
		Desafio desafio = desafios.get(idDesafio);
		
		if(desafio == null) {
			throw new ShakeItOffException("Desafio não existe!");
		}
		
		if (!desafio.verificarCompetidor(usuario)) {
			return "Deve participar do desafio para comentar check in dele.";
		}
		
		CheckIn c = desafio.getCheckIns().get(idCheckin);
		
		if( c == null) {
			throw new ShakeItOffException("Checkin não existe!");
		}
		
		String coment = "\n" + "- " + usuario.getId() + " " + usuario.getNome() + ": " + comentario;
		
		c.adicionarComentario(coment);
		
		return coment;
	}

}

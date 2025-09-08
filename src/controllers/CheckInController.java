package controllers;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import exception.ShakeItOffException;
import model.CheckIn;
import model.Desafio;
import model.Usuario;

public class CheckInController {
	
	private UsuarioController autenticacao;
	private DesafioController autenticacaO;
	private List<CheckIn> checkins =  new ArrayList<>();;
	

	public CheckInController(  UsuarioController autenticacao, DesafioController autenticacao2) {
		this.autenticacao = autenticacao;
		this.autenticacaO = autenticacao2;
	}

	public String registrarCheckIn(String idUsuario, String senha, String idDesafio, LocalDateTime dataHora,
			String atividade, int duracaoMin, String intensidade, int calorias, int distancia) {

		if (idUsuario == null || idUsuario.trim().isEmpty() || senha == null || senha.trim().isEmpty()
				|| idDesafio == null || idDesafio.trim().isEmpty()) {
			throw new ShakeItOffException("Não pode adicionar o vazio!");
		}

		autenticacao.buscarUsuarioAutenticado(idUsuario, senha);

		Usuario usuario = autenticacao.getUsuarios().get(idUsuario);

		if (!autenticacaO.getDesafiantes().containsKey(idDesafio)) {
			throw new ShakeItOffException("Desafio não existe.");
		}

		Desafio desafio = autenticacaO.getDesafiantes().get(idDesafio);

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
		CheckIn novoCheckin;
		
		if(atividade == null || atividade.trim().isEmpty()
				& duracaoMin == 0 & distancia == 0) {
			novoCheckin = new CheckIn(idCheckin, idDesafio, dataHora, idUsuario, usuario.getNome(), atividade,
				duracaoMin);
		}
		else {
			novoCheckin = new CheckIn(idCheckin, idDesafio, dataHora, idUsuario, usuario.getNome(), atividade,
					duracaoMin, intensidade, calorias, distancia);
		}

		checkins.add(novoCheckin);

		return idCheckin;
	}

	public String listarCheckinsDesafio(String idUsuario, String senha, String idDesafio) {

		autenticacao.buscarUsuarioAutenticado(idUsuario, senha);

		if (!autenticacaO.getDesafiantes().containsKey(idDesafio)) {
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

		autenticacao.buscarUsuarioAutenticado(idUsuario, senha);

		if (!autenticacao.getUsuarios().containsKey(idUsrList)) {
			return "Usuário não participa de nenhum desafio.";
		}

		Usuario usr = autenticacao.getUsuarios().get(idUsrList);

		boolean participa = false;
		for (Desafio d : autenticacaO.getDesafiantes().values()) {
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
				checkinsUsr += "Desafio: " + autenticacaO.getDesafiantes().get(c.getIdDesafio()).getTitulo() + "\n";
				total++;
			}
		}

		if (total == 0) {
			return "Ainda não houve registro de check-in.";
		}

		return checkinsUsr.trim();
	}

}

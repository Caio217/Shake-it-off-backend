package controllers;

import java.time.LocalDateTime;

import services.CheckInService;

public class CheckInController {
	private CheckInService checkin;

	public CheckInController() {
		this.checkin = new CheckInService();
	}
	
	public String registrarCheckIn(String idUsuario, String senha, String idDesafio, LocalDateTime dataHora,
			String atividade, int duracaoMin, String intensidade, int calorias, int distancia) {
		return checkin.registrarCheckIn(idUsuario, senha, idDesafio, dataHora, atividade, duracaoMin, intensidade, calorias, distancia);
	}
	
	public String listarCheckinsDesafio(String idUsuario, String senha, String idDesafio) {
		return checkin.listarCheckinsDesafio(idUsuario, senha, idDesafio);
	}
	
	public String listarCheckinsUsuario(String idUsuario, String senha, String idUsrList) {
		return checkin.listarCheckinsUsuario(idUsuario, senha, idUsrList);
	}
}

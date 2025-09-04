package controllers;
import services.DesafioService;
import java.time.LocalDate;

public class DesafioController {
	private DesafioService desafio; 
	
	public DesafioController() {
		this.desafio = new DesafioService();;
	}
	
	public String criarDesafio(String idUsuario, String senha, String titulo, String descricao, LocalDate inicio,
			LocalDate fim, int metaDicadastraDesafioariaMin, String estrategiaPontuacao) {
		return this.desafio.cadastraDesafio(idUsuario, senha, titulo, descricao, inicio, fim, metaDicadastraDesafioariaMin,
				estrategiaPontuacao);
	}


	public String ingressarNoDesafio(String idUsuario, String senha, String idDesafio) {
		return this.desafio.ingressarNoDesafio(idUsuario, senha, idDesafio);
	}

	public String listarDesafios(String idUsuario, String senha) {

		return this.desafio.listarDesafios(idUsuario, senha);
	}

	public String listarDesafiosAtivos(String idUsuario, String senha) {
		return this.desafio.listarDesafiosAtivos(idUsuario, senha);
	}

}

package shakeItOff;

import java.time.LocalDate;
import controllers.*;
import easyaccept.EasyAccept;

public class ShakeItOffFacade {
	private UsuarioController userControl;
	private DesafioController desafioControl;

	public ShakeItOffFacade() {
		userControl = new UsuarioController();
		desafioControl = new DesafioController(userControl);

	}

	public String registrarUsuario(String nome, String email, String bio, String senha) {

		return userControl.cadastrarUsuario(nome, email, bio, senha);
	}

	public String editarPerfil(String idUsuario, String senha, String novaSenha, String novoNome, String novoEmail,
			String novaBio) {

		return userControl.editarPerfil(idUsuario, senha, novaSenha, novoNome, novoEmail, novaBio);
	}

	public String listarUsuarios(String idUsuario, String senha) {

		return userControl.listarUsuarios(idUsuario, senha);
	}

	public String criarDesafio(String idUsuario, String senha, String titulo, String descricao, LocalDate inicio,
			LocalDate fim, int metaDicadastraDesafioariaMin, String estrategiaPontuacao) {
		return this.desafioControl.cadastraDesafio(idUsuario, senha, titulo, descricao, inicio, fim,
				metaDicadastraDesafioariaMin, estrategiaPontuacao);
	}

	public String ingressarNoDesafio(String idUsuario, String senha, String idDesafio) {
		return this.desafioControl.ingressarNoDesafio(idUsuario, senha, idDesafio);
	}

	public String listarDesafios(String idUsuario, String senha) {

		return this.desafioControl.listarDesafios(idUsuario, senha);
	}

	public String listarDesafiosAtivos(String idUsuario, String senha) {
		return this.desafioControl.listarDesafiosAtivos(idUsuario, senha);
	}

	public String registrarCheckin(String idUsuario, String senha, String idDesafio, String dataHora, String atividade,
			int duracaoMin, String intensidade, int calorias, int distancia) {
		return desafioControl.registrarCheckIn(idUsuario, senha, idDesafio, dataHora, atividade, duracaoMin,
				intensidade, calorias, distancia);
	}

	public String listarCheckinsDoDesafio(String idUsuario, String senha, String idDesafio) {
		return desafioControl.listarCheckinsDesafio(idUsuario, senha, idDesafio);
	}

	public String listarCheckinsDoUsuario(String idUsuario, String senha, String idUsuarioList) {
		return desafioControl.listarCheckinsUsuario(idUsuario, senha, idUsuarioList);
	}

	public String finalizarDesafio(String idUsuario, String senha, String idDesafio) {
		return desafioControl.FinalizarDesafio(idUsuario, senha, idDesafio);
	}

	public String calcularRankingDesafio(String idUsuario, String senha, String idDesafio) {
		return desafioControl.calcularRankingUsuario(idUsuario, senha, idDesafio);
	}

	public String visualizarRankingDesafio(String idUsuario, String senha, String idDesafio, int topN) {
		return this.desafioControl.visualizarRankingDesafio(idUsuario, senha, idDesafio, topN);
	}

	public String gerarRelatorioAtividades(String idUsuario, String senha, LocalDate inicio, LocalDate fim) {
		return this.desafioControl.gerarRelatorioAtividades(idUsuario, senha, inicio, fim);
	}

	public String curtirCheckin(String idUsuario, String senha, String idDesafio, String idCheckin) {
		return desafioControl.curtirCheckin(idUsuario, senha, idDesafio, idCheckin);
	}

	public String comentarCheckin(String idUsuario, String senha, String idDesafio, String idCheckin,
			String comentario) {
		return desafioControl.comentarCheckin(idUsuario, senha, idDesafio, idCheckin, comentario);
	}

	public static void main(String[] args) {
		args = new String[] { "shakeItOff.ShakeItOffFacade", "testes_aceitacao/use_test_case_registrarUsuario.txt",
				"testes_aceitacao/use_test_case_editarPerfil.txt", "testes_aceitacao/use_test_case_listarUsuarios.txt",
				"testes_aceitacao/use_test_case_criarDesafio.txt",
				"testes_aceitacao/use_test_case_ingressarNoDesafio.txt",
				"testes_aceitacao/use_test_case_listarDesafios.txt",
				"testes_aceitacao/use_test_case_registrarCheckin.txt",
				"testes_aceitacao/use_test_case_listarCheckinsDoDesafio.txt",
				"testes_aceitacao/use_test_case_listarCheckinsDoUsuario.txt",
				"testes_aceitacao/use_test_case_finalizarDesafio.txt",
				"testes_aceitacao/use_test_case_calcularRankingDesafio.txt",
				"testes_aceitacao/use_test_case_visualizarRankingDesafio.txt",
				"testes_aceitacao/use_test_case_gerarRelatorioAtividades.txt",
				"testes_aceitacao/use_test_case_curtirCheckin.txt",
				"testes_aceitacao/use_test_case_comentarCheckin.txt" };
		EasyAccept.main(args);
	}
}

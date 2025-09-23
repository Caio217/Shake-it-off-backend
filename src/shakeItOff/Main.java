package shakeItOff;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		ShakeItOffFacade fachada = new ShakeItOffFacade();
		String escolha = "";
		Scanner sc = new Scanner(System.in);
		while (true) {
			escolha = menu(sc);
			comando(escolha, fachada, sc);

		}
	}

	private static String menu(Scanner sc) {
		System.out.print("\n(C)Cadastrar Usuario\n" + "(E)Editar Perfil\n" + "(L)Listar Usuarios\n" + "(D)Desafio\n"
				+ "(A)Participar do Desafio\n" + "(T)Listar Desafio\n" + "(R)registrar Checkin\n"
				+ "(V)Listar Checkin do Desafio\n" + "(U)Listar Checkin do Usuario\n" + "(F)Finalizar Desafio\n"
				+ "(K)Calcular Ranking do Desafio\n" + "(P)Listar Ranking\n" + "(X)Gerar Relatório de Atividades\n"
				+ "(G)Curtir Checkin\n" + "(H)Comentar Checkin\n");
		System.out.println("Opção> ");
		String escolha = sc.next().toUpperCase();
		sc.nextLine();
		return escolha;
	}

	private static void comando(String opcao, ShakeItOffFacade fachada, Scanner sc) {
		switch (opcao) {
		case "C":
			cadastrarUsuario(fachada, sc);
			break;
		case "E":
			editarPerfil(fachada, sc);
			break;
		case "L":
			listarUsuarios(fachada, sc);
			break;
		case "D":
			DesafioDeUsuario(fachada, sc);
			break;
		case "A":
			cadastraNoDesafio(fachada, sc);
			break;
		case "T":
			listaDesafio(fachada, sc);
			break;
		case "R":
			registrarCheckin(fachada, sc);
			break;
		case "V":
			listarCheckinDesafio(fachada, sc);
			break;
		case "U":
			listarCheckinUsuario(fachada, sc);
			break;
		case "F":
			finalizarDesafio(fachada, sc);
			break;
		case "K":
			calcularRanking(fachada, sc);
			break;
		case "P":
			ExibirRanking(fachada, sc);
			break;
		case "X":
			gerarRelatorio(fachada, sc);
			break;
		case "G":
			curtirCheckIn(fachada, sc);
			break;
		case "H":
			comentarCheckIn(fachada, sc);
			break;
		default:
			System.out.print("OPÇÃO INVÁLIDA!");
		}
	}

	private static void gerarRelatorio(ShakeItOffFacade fachada, Scanner sc) {
		System.out.print("IdUsuario: ");
		String idUsuario = sc.nextLine();
		System.out.print("senha: ");
		String senha = sc.nextLine();
		System.out.println("Data Inicial (DD-MM-YYYY) :");
		DateTimeFormatter formatar = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String dataInicial = sc.nextLine();
		LocalDate localDataInicial = LocalDate.parse(dataInicial, formatar);
		System.out.println("Data Final (DD-MM-YYYY) :");
		String DataFinal = sc.nextLine();
		LocalDate localDataFinal = LocalDate.parse(DataFinal, formatar);
		System.out.println(fachada.gerarRelatorioAtividades(idUsuario, senha, localDataInicial, localDataFinal));

	}

	private static void ExibirRanking(ShakeItOffFacade fachada, Scanner sc) {
		System.out.print("IdUsuario: ");
		String idUsuario = sc.nextLine();
		System.out.print("senha: ");
		String senha = sc.nextLine();
		System.out.print("IdDesafio: ");
		String idDesafio = sc.nextLine();
		System.out.print("TopN: ");
		String topN = sc.nextLine();
		System.out.print(fachada.visualizarRankingDesafio(idUsuario, senha, idDesafio, Integer.parseInt(topN)));

	}

	private static void listaDesafio(ShakeItOffFacade fachada, Scanner sc) {
		System.out.println("(H)Listar Desafio ou (S)ListaDesafioAtivo");
		String subMenu = sc.next().toUpperCase();
		switch (subMenu) {
		case "H":
			sc.nextLine();
			System.out.println("Id do usuario: ");
			String id = sc.nextLine();
			System.out.println("Digita a senha: ");
			String senha = sc.nextLine();
			String out = fachada.listarDesafios(id, senha);
			System.out.println(out);
			break;
		case "S":
			sc.nextLine();
			System.out.println("Id do usuario: ");
			String ida = sc.nextLine();
			System.out.println("Digita a senha: ");
			String senhaa = sc.nextLine();
			String outa = fachada.listarDesafiosAtivos(ida, senhaa);
			System.out.println(outa);
			break;
		default:
			System.out.print("OPÇÃO INVÁLIDA!");
		}
	}

	private static void cadastraNoDesafio(ShakeItOffFacade fachada, Scanner sc) {
		System.out.println("Id do usúario");
		String id = sc.nextLine();
		System.out.println("Senha do usúario: ");
		String senha = sc.nextLine();
		System.out.println("Id do desafio: ");
		String IdDesafio = sc.nextLine();
		String saida = fachada.ingressarNoDesafio(id, senha, IdDesafio);
		System.out.println(saida);

	}

	private static void DesafioDeUsuario(ShakeItOffFacade fachada, Scanner sc) {
		System.out.print("IdUsuario: ");
		String id = sc.nextLine();
		System.out.println("Senha de Usuario:");
		String senha = sc.nextLine();
		System.out.println("titulo: ");
		String titulo = sc.nextLine();
		System.out.println("Descrição: ");
		String descricao = sc.nextLine();
		System.out.print("Data inicial (dd/MM/YYYY): ");
		DateTimeFormatter formatar = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String dataInicial = sc.nextLine();
		LocalDate localDataInicial = LocalDate.parse(dataInicial, formatar);
		System.out.print("Data Final (dd/MM/YYYY): ");
		String dataFinal = sc.nextLine();
		LocalDate localDataFinal = LocalDate.parse(dataFinal, formatar);
		System.out.println("Meta Diaria: ");
		String meta = sc.nextLine();
		System.out.println("Estrategia de Pontuação: ");
		String pontuacao = sc.nextLine();
		String criar = fachada.criarDesafio(id.toUpperCase(), senha, titulo, descricao, localDataInicial,
				localDataFinal, Integer.parseInt(meta), pontuacao);
		System.out.println(criar);
	}

	private static void cadastrarUsuario(ShakeItOffFacade fachada, Scanner sc) {
		System.out.print("Nome: ");
		String nome = sc.nextLine();
		System.out.print("Email: ");
		String email = sc.nextLine();
		System.out.print("Senha: ");
		String senha = sc.nextLine();
		System.out.println("Biografia: ");
		String bio = sc.nextLine();
		System.out.print(fachada.registrarUsuario(nome, email, bio, senha));
	}

	private static void editarPerfil(ShakeItOffFacade fachada, Scanner sc) {
		System.out.print("Id: ");
		String id = sc.nextLine();
		System.out.print("Senha: ");
		String senha = sc.nextLine();
		System.out.print("Nova Senha: ");
		String novaSenha = sc.nextLine();
		System.out.print("Novo Nome: ");
		String nome = sc.nextLine();
		System.out.print("Novo Email: ");
		String email = sc.nextLine();
		System.out.print("Nova Biografia: ");
		String bio = sc.nextLine();
		System.out.print(fachada.editarPerfil(id, senha, novaSenha, nome, email, bio));
	}

	private static void listarUsuarios(ShakeItOffFacade fachada, Scanner sc) {
		System.out.print("Id: ");
		String id = sc.nextLine();
		System.out.print("Senha ");
		String senha = sc.nextLine();
		System.out.print(fachada.listarUsuarios(id, senha));
	}

	private static void registrarCheckin(ShakeItOffFacade fachada, Scanner sc) {
		System.out.print("Id: ");
		String id = sc.nextLine();
		System.out.print("Senha: ");
		String senha = sc.nextLine();
		System.out.print("idDesafio: ");
		String idDesafio = sc.nextLine();
		System.out.print("dataHora(DD-MM-YYYY HH:MM:SS):");
		String datahora = sc.nextLine();
		System.out.print("Atividade: ");
		String atividade = sc.nextLine();
		System.out.print("DuraçãoMin: ");
		int duracaoMin = sc.nextInt();
		sc.nextLine();
		System.out.print("Intensidade: ");
		String intensidade = sc.nextLine();
		System.out.print("Calorias: ");
		int calorias = sc.nextInt();
		sc.nextLine();
		System.out.print("Distancia: ");
		int distancia = sc.nextInt();
		sc.nextLine();
		System.out.print(fachada.registrarCheckin(id, senha, idDesafio, datahora, atividade, duracaoMin, intensidade,
				calorias, distancia));
	}

	private static void listarCheckinDesafio(ShakeItOffFacade fachada, Scanner sc) {
		System.out.print("IdUsuario: ");
		String idUsuario = sc.nextLine();
		System.out.print("senha: ");
		String senha = sc.nextLine();
		System.out.print("IdDesafio: ");
		String idDesafio = sc.nextLine();
		System.out.print(fachada.listarCheckinsDoDesafio(idUsuario, senha, idDesafio));
	}

	private static void listarCheckinUsuario(ShakeItOffFacade fachada, Scanner sc) {
		System.out.print("IdUsuario: ");
		String idUsuario = sc.nextLine();
		System.out.print("senha: ");
		String senha = sc.nextLine();
		System.out.print("IdUsuario: ");
		String idUser = sc.nextLine();
		System.out.print(fachada.listarCheckinsDoUsuario(idUsuario, senha, idUser));
	}

	private static void finalizarDesafio(ShakeItOffFacade fachada, Scanner sc) {
		System.out.println("Id do usúario");
		String id = sc.nextLine();
		System.out.println("Senha do usúario: ");
		String senha = sc.nextLine();
		System.out.println("Id do desafio: ");
		String IdDesafio = sc.nextLine();
		System.out.println(fachada.finalizarDesafio(id, senha, IdDesafio));

	}

	private static void calcularRanking(ShakeItOffFacade fachada, Scanner sc) {
		System.out.print("IdUsuario: ");
		String idUsuario = sc.nextLine();
		System.out.print("senha: ");
		String senha = sc.nextLine();
		System.out.print("IdDesafio: ");
		String idDesafio = sc.nextLine();
		System.out.print(fachada.calcularRankingDesafio(idUsuario, senha, idDesafio));
	}

	private static void curtirCheckIn(ShakeItOffFacade fachada, Scanner sc) {
		System.out.print("IdUsuario: ");
		String idUsuario = sc.nextLine();
		System.out.print("senha: ");
		String senha = sc.nextLine();
		System.out.print("IdDesafio: ");
		String idDesafio = sc.nextLine();
		System.out.print("Id checkin: ");
		String idCheckin = sc.nextLine();
		System.out.print(fachada.curtirCheckin(idUsuario, senha, idDesafio, idCheckin));
	}

	private static void comentarCheckIn(ShakeItOffFacade fachada, Scanner sc) {
		System.out.print("IdUsuario: ");
		String idUsuario = sc.nextLine();
		System.out.print("senha: ");
		String senha = sc.nextLine();
		System.out.print("IdDesafio: ");
		String idDesafio = sc.nextLine();
		System.out.print("Id checkin: ");
		String idCheckin = sc.nextLine();
		System.out.print("Comentario: ");
		String comentario = sc.nextLine();
		System.out.print(fachada.comentarCheckin(idUsuario, senha, idDesafio, idCheckin, comentario));
	}

}

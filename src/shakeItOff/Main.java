package shakeItOff;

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
		System.out.print("\n\n(C)Cadastrar Usuario\n" + "(E)Editar Perfil\n" + "(L)Listar Usuarios\n" + "Opção> ");
		String escolha = sc.next().toUpperCase();
		if (escolha.equals("B")) {
			System.out.println("(I) Incluir time em campeonato ou (V) Verificar se time está em campeonato? ");
			escolha = sc.next().toUpperCase();
		} else if (escolha.equals("T")) {
			System.out.println("(A)Apostar ou (S)Status das Apostas? ");
			escolha = sc.next().toUpperCase();
		}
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
		default:
			System.out.print("OPÇÃO INVÁLIDA!");
		}
	}

	private static void cadastrarUsuario( ShakeItOffFacade fachada, Scanner sc) {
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

	private static void editarPerfil( ShakeItOffFacade fachada, Scanner sc) {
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

	private static void listarUsuarios( ShakeItOffFacade fachada, Scanner sc) {
		System.out.print("Id: ");
		String id = sc.nextLine();
		System.out.print("Senha ");
		String senha = sc.nextLine();
		System.out.print(fachada.listarUsuarios(id, senha));
	}

}

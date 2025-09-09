package shakeItOff;

import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controllers.UsuarioController;
import exception.ShakeItOffException;


class UsuarioControllerTest {
	private UsuarioController us; 
	
	@BeforeEach
	void adicionarUsuario(){
		this.us= new UsuarioController(); 
		//this.usuario1 = new Usuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir");
		//this.usuario2 = new Usuario("Carlos Emanoel","kakadeus8@gmail.com","070405","Deus é Fiel");
		//this.usuario2 = new 
		//this.usuario3 = new 
		//this.usuario4 = new 
		//this.usuario5 = new 
		
		
	}
	

	@Test
	void cadastraUmUsuarioComSucesso() {
		String resultado = this.us.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir"); 
		assertEquals("USR1",resultado);
	}
	@Test
	void cadastraUmUsuariovazio() {
		try {
			this.us.cadastrarUsuario( " "," " ," " ," ");
		
		}catch (ShakeItOffException i) {
			assertEquals("Nao pode adicionar vazio!", i.getMessage()); 
		}
		
	}
	@Test
	void  cadastraUmUsuarioComSenhaMenorDoQue6() {
		try {
			this.us.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "oi2", "Nunca Desistir");
		}catch (ShakeItOffException i) {
			assertEquals("Erro de autenticação de usuário: a senha não corresponde ao Id do usuário.", i.getMessage());
		}
	}

	@Test
	void cadastraUmUsuarioJaCadastrado() {
		this.us.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir");
		String resultado = this.us.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir");
		 assertEquals("Email já cadastrado.", resultado); 
		
	}
	@Test
	void EditarPerfilQuantoUsuarioNaoExisti() {
		try {
			this.us.editarPerfil("USR10", "147258","145678", "lucasddd","lucas.kai@gmail.com",  "Está tudo bem em chorar. Está tudo bem em fugir. Apenas não desista.");
		}catch (ShakeItOffException i) {
			assertEquals("A senha não corre", i.getMessage());
		}
	}
	void EditarOPerfilQuantoOEmailEIqual() {
		this.us.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir"); 
		String resultado = this.us.editarPerfil("URS1", "123456", "147258", "rICARDO", "lucasRicardorbd@gmail.com", "Nunca Desistir"); 
		assertEquals("Não foi possível atualizar o perfil: email já cadastrado.", resultado); 
	}

	@Test
	void editarPerfil() {
		this.us.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir");
		String resultado = this.us.editarPerfil("USR1", "123456", "145678", "lucasddd","lucas.kai@gmail.com",  "Está tudo bem em chorar. Está tudo bem em fugir. Apenas não desista.");
		assertEquals("Perfil atualizado", resultado); 
	}
	
	@Test 
	void ListaUsuariosComUsuarioNaoExisti() {
		try {
			this.us.listarUsuarios("Caio", "242424"); 
			

		}catch (ShakeItOffException i) {
			assertEquals("Erro de autenticação de usuário: a senha não corresponde ao Id do usuário.", i.getMessage()); 
		}
	}
		
	
	@Test
	void listaUsuario() {
		this.us.cadastrarUsuario("Lucas","lucaskai@gmail.com", "123456", "Nunca Desista!!");
		String resultado  = this.us.listarUsuarios("USR1", "123456");
		assertEquals("[USR1] Lucas (lucaskai@gmail.com) Nunca Desista!!\n", resultado); 
	}
	
	@Test 
	void ListaOrdemDoUsuario() {
		this.us.cadastrarUsuario("Lucas","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir");
		this.us.cadastrarUsuario("Caio","Caioadelta@gmail.coM", "125469", "AHAHAH");
		String resultado = this.us.listarUsuarios("USR1", "123456");
		assertEquals("[USR2] Caio (Caioadelta@gmail.coM) AHAHAH\n[USR1] Lucas (lucasRicardorbd@gmail.com) Nunca Desistir\n", resultado); 
	}
}

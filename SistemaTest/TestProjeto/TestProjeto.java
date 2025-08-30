package TestProjeto;

import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import shakeItOff.*;


class TestProjeto {
	private SistemaShakeItOff shake; 
	private Usuario usuario1; 
	//private Usuario usuario2;
	//private Usuario usuario3;
	//private Usuario usuario4;
	
	@BeforeEach
	void adicionarUsuario(){
		this.shake= new SistemaShakeItOff(); 
		this.usuario1 = new Usuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir"); 
		//this.usuario2 = new 
		//this.usuario3 = new 
		//this.usuario4 = new 
		//this.usuario5 = new 
		
		
	}
	

	@Test
	void cadastraUmUsuarioComSucesso() {
		String resultado = this.shake.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir"); 
		assertEquals("USR1",resultado);
		}
	
	@Test
	void cadastraUmUsuariovazio() {
		try {
			this.shake.cadastrarUsuario( " "," " ," " ," ");
		
		}catch (ShakeItOffException i) {
			assertEquals("Nao pode adicionar vazio!", i.getMessage()); 
		}
		
	}
	@Test
	void  cadastraUmUsuarioComSenhaMenorDoQue6() {
		try {
			this.shake.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "oi2", "Nunca Desistir");
		}catch (ShakeItOffException i) {
			assertEquals("Senha precisa ter pelo menos seis caracteres!", i.getMessage());
		}
	}

	@Test
	void cadastraUmUsuarioJaCadastrado() {
		this.shake.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir");
		String resultado = this.shake.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir");
		 assertEquals("Email já cadastrado.", resultado); 
		
	}
	@Test
	void EditarPerfilQuantoUsuarioNaoExisti() {
		try {
			this.shake.editarPerfil("USR10", "147258","145678", "lucasddd","lucas.kai@gmail.com",  "Está tudo bem em chorar. Está tudo bem em fugir. Apenas não desista.");
		}catch (ShakeItOffException i) {
			assertEquals("Usuario não encontrado", i.getMessage());
		}
	}
	void EditarOPerfilQuantoOEmailEIqual() {
		this.shake.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir"); 
		String resultado = this.shake.editarPerfil("URS1", "123456", "147258", "rICARDO", "lucasRicardorbd@gmail.com", "Nunca Desistir"); 
		assertEquals("Não foi possível atualizar o perfil: email já cadastrado.", resultado); 
	}

	@Test
	void editarPerfil() {
		this.shake.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir");
		String resultado = this.shake.editarPerfil("USR1", "123456", "145678", "lucasddd","lucas.kai@gmail.com",  "Está tudo bem em chorar. Está tudo bem em fugir. Apenas não desista.");
		assertEquals("Perfil atualizado", resultado); 
	}
	
	@Test 
	void ListaUsuariosComUsuarioNaoExisti() {
		String resultado = this.shake.listarUsuarios("Caio", "242424"); 
		assertEquals("Usuario nao existe", resultado); 
	}
	@Test
	void listaUsuario() {
		this.shake.cadastrarUsuario("Lucas","lucaskai@gmail.com", "123456", "Nunca Desista!!");
		String resultado  = this.shake.listarUsuarios("USR1", "123456");
		assertEquals("[USR1] Lucas (lucaskai@gmail.com) Nunca Desista!!\n", resultado); 
	}
	@Test 
	void ListaOrdemDoUsuario() {
		this.shake.cadastrarUsuario("Lucas","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir");
		this.shake.cadastrarUsuario("Caio","Caioadelta@gmail.coM", "125469", "AHAHAH");
		String resultado = this.shake.listarUsuarios("USR1", "123456");
		assertEquals("[USR2] Caio (Caioadelta@gmail.coM) AHAHAH\n[USR1] Lucas (lucasRicardorbd@gmail.com) Nunca Desistir\n", resultado); 
	}
	
}
		
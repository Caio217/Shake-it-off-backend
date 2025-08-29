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
		try {
				this.shake.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir");
				this.shake.cadastrarUsuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir");
			
		}catch (ShakeItOffException i) {
			assertEquals("Não foi possível atualizar o perfil: email já cadastrado.", i.getMessage()); 
		}
	}
}
		
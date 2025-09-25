package shakeItOff;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Usuario;

class UsuarioTest {
	private Usuario usuario; 
	private Usuario usuario2; 

	@BeforeEach
	void setUp(){
		this.usuario =  new Usuario("João", "joao@email.com", "Minha bio", "123456");
		this.usuario2= new  Usuario("Lucas", "lucas@email.com", "Estudante de LP2", "123456");
		this.usuario2.setId("USR1");
	}

	@Test
	void testVerificarSenhaCorreta() {
		assertTrue(this.usuario.verificarSenha("123456")); 
		
	}
	@Test 
	void testVerificarSenhaIncorreta() {
		assertFalse(this.usuario.verificarSenha("123658"));
	}
	@Test
	void testEditarPerfil() {
		this.usuario2.editarPerfil("Lucas Ricardo", "lucasricardorbd", "147258", "Bio Nova");
	}
	@Test
	void testCompareTo() {
		assertTrue(this.usuario.compareTo(usuario2) < 0 ); 
		assertTrue(this.usuario2.compareTo(usuario) > 0 ); 
		assertEquals(0, this.usuario2.compareTo(new Usuario("Lucas", "lucasassas@email.com", "Estudante de LP2", "123456")));
	}
	@Test
	void testEqualsEmailIgual() {
		Usuario copia = new Usuario("João", "lucas@email.com", "Minha bio", "123456");
		assertEquals(this.usuario2, copia); 
		
	}
	
	@Test
	void testToString() {
		String esperado = "[USR1] Lucas (lucas@email.com) Estudante de LP2"; 
		assertEquals(esperado, this.usuario2.toString()); 
	}
}

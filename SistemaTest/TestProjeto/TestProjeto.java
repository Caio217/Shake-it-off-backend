package TestProjeto;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exception.ShakeItOffException;
import model.Usuario;
import shakeItOff.*;


class TestProjeto {
	private SistemaShakeItOff shake; 
	private Usuario usuario1; 
	private Usuario usuario2;
	//private Usuario usuario3;
	//private Usuario usuario4;
	
	@BeforeEach
	void adicionarUsuario(){
		this.shake= new SistemaShakeItOff(); 
		this.usuario1 = new Usuario("Lucas Ricardo Silva","lucasRicardorbd@gmail.com", "123456", "Nunca Desistir");
		this.usuario2 = new Usuario("Carlos Emanoel","kakadeus8@gmail.com","070405","Deus é Fiel");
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
	
	@Test
	void testCadastrarDesafioComDadosValidos() {
        String idUsuario = shake.cadastrarUsuario("Carlos Emanoel", "kakadeus8@gmail.com", "070405", "Deus é Fiel");

        String idDesafio = shake.cadastraDesafio(idUsuario, "070405", "Desafio X", "descrição",
                LocalDate.now(), LocalDate.now().plusDays(7), 10, "SIMPLES");

        assertNotNull(idDesafio);
        assertTrue(idDesafio.startsWith("DSF"));
    }

    @Test
	void testCadastrarDesafioComMetaInvalida() {
    	ShakeItOffException ex = assertThrows(ShakeItOffException.class, () -> {
    	shake.cadastraDesafio("Carlos Emanoel","kakadeus8@gmail.com","070405","Deus é Fiel",
                LocalDate.now(), LocalDate.now().plusDays(7), 0, "SIMPLES");
    });
    assertEquals("Meta não existe!!", ex.getMessage());
    }

    @Test
	void testCadastrarDesafioComDatasInvalidas() {
    	ShakeItOffException ex = assertThrows(ShakeItOffException.class, () -> {
    		shake.cadastraDesafio("Carlos Emanoel","kakadeus8@gmail.com","070405","Deus é Fiel",
    				LocalDate.now().plusDays(10), LocalDate.now(), 5, "SIMPLES");
    	});
    	assertEquals("Data inicial não pode ser depois da data final!", ex.getMessage());
    }

    @Test
    void testIngressarEmDesafioValido() {
        String idUsuario = shake.cadastrarUsuario("Carlos Emanoel", "k@k.com", "070405", "bio");

        String idDesafio = shake.cadastraDesafio(idUsuario, "070405", "Desafio Corrida", "desc",
                LocalDate.now().minusDays(1), LocalDate.now().plusDays(5), 5, "SIMPLES");

        String resposta = shake.ingressarNoDesafio(idUsuario, "070405", idDesafio);

        assertEquals("Você está participando!", resposta);
    }

	@Test
    void testIngressarEmDesafioForaDoPeriodo() {
        String idUsuario = shake.cadastrarUsuario("Carlos Emanoel", "k@k.com", "070405", "bio");

        String idDesafio = shake.cadastraDesafio(idUsuario, "070405", "Desafio Corrida", "desc",
                LocalDate.now().plusDays(5), LocalDate.now().plusDays(10), 5, "SIMPLES");

        String resposta = shake.ingressarNoDesafio(idUsuario, "070405", idDesafio);

        assertEquals("Não foi possível entrar no desafio.", resposta);
    }

	//teste com falha a ser corrigida
	//@Test
    void testListarDesafios() {
        String idUsuario = shake.cadastrarUsuario("Carlos Emanoel", "k@k.com", "070405", "bio");

        shake.cadastraDesafio(idUsuario, "070405", "Desafio 1", "desc",
                LocalDate.now(), LocalDate.now().plusDays(5), 5, "SIMPLES");

        String lista = shake.listarDesafios(idUsuario, "070405");

        assertTrue(lista.contains("Desafio 1"));
        assertTrue(lista.contains("Participantes"));
    }

	//teste com falha a ser corrigida
	//@Test
    void testListarDesafiosAtivos() {
        String idUsuario = shake.cadastrarUsuario("Carlos Emanoel", "k@k.com", "070405", "bio");

        shake.cadastraDesafio(idUsuario, "070405", "Desafio 1", "desc",
                LocalDate.now().minusDays(1), LocalDate.now().plusDays(1), 5, "SIMPLES");

        String lista = shake.listarDesafiosAtivos(idUsuario, "070405");

        assertTrue(lista.contains("Participantes"));
    }
	
	@Test
	void testListarDesafiosAtivosSemDesafioAtivo() {
        String idUsuario = shake.cadastrarUsuario("Carlos Emanoel", "k@k.com", "070405", "bio");

        shake.cadastraDesafio(idUsuario, "070405", "Desafio 1", "desc",
                LocalDate.now().plusDays(5), LocalDate.now().plusDays(10), 5, "SIMPLES");

        String lista = shake.listarDesafiosAtivos(idUsuario, "070405");

        assertEquals("Nenhum desafio ativo no momento.", lista);
    }
	
	@Test
	void testNaoPermiteCadastrarUsuarioComCamposVazios() {
		ShakeItOffException ex = assertThrows(ShakeItOffException.class, () -> {
    	shake.cadastrarUsuario(" ", "k@k.com", "070405", "bio");
		});
		assertEquals("Nao pode adicionar vazio!", ex.getMessage());
	}

	@Test
	void testNaoPermiteSenhaComMenosDeSeisCaracteres() {
		ShakeItOffException ex = assertThrows(ShakeItOffException.class, () -> {
    	shake.cadastrarUsuario("Carlos", "kakadeus8@gmail.com", "0704", "Deus é Fiel");
		});
		assertEquals("Senha precisa ter pelo menos seis caracteres!", ex.getMessage());
		}

	@Test
	void testNaoPermiteEmailDuplicado() {
		shake.cadastrarUsuario("Carlos Emanoel","kakadeus8@gmail.com","070405","Deus é Fiel");
		String resposta = shake.cadastrarUsuario("Carlos Emanoel","kakadeus8@gmail.com","070405","Deus é Fiel");
		assertEquals("Email já cadastrado.", resposta);
	}
	
}
		
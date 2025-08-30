package shakeItOff;

import java.util.Objects;

public class Usuario implements Comparable<Usuario> {
        private String id;
        private String nome;
        private String email;
        private String senha;
        private String biografia;

        public Usuario( String nome, String email, String senha, String biografia) {
                this.nome = nome;
                this.email = email;
                this.senha = senha;
                this.biografia = biografia;
        }

        public String getSenha() {
			return senha;
		}

		public boolean verificarSenha(String senha) {
                return this.senha.equals(senha);
        }
        public void editarPerfil(String nome, String email, String senha, String biografia) {
        	this.nome = nome;
        	this.email = email;
        	this.senha = senha;
        	this.biografia = biografia;
        }
     
		public String getEmail() {
			return email;
		}
		

		public void setId(String id) {
			this.id = id;
		}
		@Override
		public int compareTo(Usuario outro) {
			return this.nome.compareTo(outro.nome);
		}

		@Override
        public int hashCode() {
                return Objects.hash(email);
        }

        @Override
        public boolean equals(Object obj) {
                if (this == obj)
                        return true;
                if (obj == null)
                        return false;
                if (getClass() != obj.getClass())
                        return false;
                Usuario other = (Usuario) obj;
                return Objects.equals(email, other.email);
        }

        @Override
        public String toString() {
                return "["+ id +"] " + nome + " (" + email + ") " + biografia;
        }

		public String getId() {
			return id;
		}

		public String getNome() {
			return nome;
		}
}

// public String
//}
package shakeItOff;

import java.util.Objects;

public class Usuario {
        //private String id;
        private String nome;
        private String email;
        private String senha;
        private String biografia;

        public Usuario(String nome, String email, String senha, String biografia) {
                //this.id = id;
                this.nome = nome;
                this.email = email;
                this.senha = senha;
                this.biografia = biografia;
        }

        public boolean verificarSenha(String senha) {
                return this.senha.equals(senha);
        }
        public void alterarNome(String nome) {
        	this.nome = nome;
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
                return nome + "(" + email + ")" + biografia;
        }
}

// public String
//}
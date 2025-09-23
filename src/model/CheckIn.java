package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CheckIn implements Comparable<CheckIn> {
	
	private String id;    // Ex: CHK1
    private String idDesafio;   //  DSF1
    private String dataHora;
    private String idUsuario;
    private String nomeUsuario;
    private String atividade;
    private int duracaoMin;
    private String intensidade = ""; 
    private int calorias = 0;
    private int distancia = 0; 
    private int likes;
    private List<Usuario> usuariosCurtiu;
    private String comentarios;

    public CheckIn(String id, String idDesafio, LocalDateTime dataHora, String idUsuario, String nomeUsuario,
                   String atividade, int duracaoMin, String intensidade, int calorias, int distancia) {
    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data = dataHora.format(formatter);
        this.id = id;
        this.idDesafio = idDesafio;
        this.dataHora = data;
        this.idUsuario = idUsuario;
        this.nomeUsuario = nomeUsuario;
        this.atividade = atividade;
        this.duracaoMin = duracaoMin;
        this.intensidade = intensidade;
        this.calorias = calorias;
        this.distancia = distancia;
        this.likes = 0;
        this.usuariosCurtiu = new ArrayList<>();
        this.comentarios = "Comentários:" + "\n";
    }
    
    public CheckIn(String id, String idDesafio, LocalDateTime dataHora, String idUsuario, String nomeUsuario,
            String atividade, int duracaoMin) {

    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String data = dataHora.format(formatter);
		this.id = id;
    	this.idDesafio = idDesafio;
    	this.dataHora = data;
    	this.idUsuario = idUsuario;
    	this.nomeUsuario = nomeUsuario;
    	this.atividade = atividade;
    	this.duracaoMin = duracaoMin;
    	this.likes = 0;
    	this.comentarios = "Comentários:" + "\n";
    }
    
    public void adicionarLike() {
    	likes++;
    }
    
    public void adicionarUsuarioCurtiu(Usuario usr) {
    	usuariosCurtiu.add(usr);
    }
    
    public List<Usuario> getUsuariosCurtiu(){
    	return usuariosCurtiu;
    }
    public void adicionarComentario(String comentario) {
    	comentarios += comentario;
    }

    public String getId() {
        return id;
    }

    public String getIdDesafio() {
        return idDesafio;
    }

    public String getDataHora() {
        return dataHora;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public String getAtividade() {
        return atividade;
    }

    public int getDuracaoMin() {
        return duracaoMin;
    }

    public String getIntensidade() {
        return intensidade;
    }

    public int getCalorias() {
        return calorias;
    }

    public int getDistancia() {
        return distancia;
    }
    
    public String getDetalherAtividade() {
    	return "#" + this.id + " " + this.atividade + " " + this.duracaoMin + "min " + this.intensidade; 
    }

   @Override
	public String toString() {
    	return "[" + id + "] " + dataHora + " - [" + idUsuario + "] " + nomeUsuario + " - "
    			+ atividade + " - " + duracaoMin + "min - " + "INTENSIDADE: " + intensidade + " - "
    			+ calorias + " kcal" + "\n" + "likes: " + likes + "\n" + comentarios;
    }
   
   @Override
	public int compareTo(CheckIn o) {
		return this.dataHora.compareTo(o.dataHora);
	}

}
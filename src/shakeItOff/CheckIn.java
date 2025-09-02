package shakeItOff;

import java.time.LocalDateTime;

public class CheckIn {

	    private String id;    // Ex: CHK1
	    private String idDesafio;   //  DSF1
	    private LocalDateTime dataHora;
	    private String idUsuario;
	    private String nomeUsuario;
	    private String atividade;
	    private int duracaoMin;
	    private String intensidade = ""; 
	    private int calorias = 0;
	    private int distancia = 0; 

	    public CheckIn(String id, String idDesafio, LocalDateTime dataHora, String idUsuario, String nomeUsuario,
	                   String atividade, int duracaoMin, String intensidade, int calorias, int distancia) {
	        this.id = id;
	        this.idDesafio = idDesafio;
	        this.dataHora = dataHora;
	        this.idUsuario = idUsuario;
	        this.nomeUsuario = nomeUsuario;
	        this.atividade = atividade;
	        this.duracaoMin = duracaoMin;
	        this.intensidade = intensidade;
	        this.calorias = calorias;
	        this.distancia = distancia;
	    }
	    
	    public CheckIn(String id, String idDesafio, LocalDateTime dataHora, String idUsuario, String nomeUsuario,
                String atividade, int duracaoMin) {
	    	this.id = id;
	    	this.idDesafio = idDesafio;
	    	this.dataHora = dataHora;
	    	this.idUsuario = idUsuario;
	    	this.nomeUsuario = nomeUsuario;
	    	this.atividade = atividade;
	    	this.duracaoMin = duracaoMin;
	    }

	    public String getId() {
	        return id;
	    }

	    public String getIdDesafio() {
	        return idDesafio;
	    }

	    public LocalDateTime getDataHora() {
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

	   @Override
		public String toString() {
	    	return "[" + idDesafio + "] " + dataHora + " - [" + idUsuario + "] " + nomeUsuario + " - "
	    			+ atividade + " - " + duracaoMin + "min - " + "INTENCIDADE: " + intensidade + " - "
	    			+ calorias + "kcal";
	    }
	
	}

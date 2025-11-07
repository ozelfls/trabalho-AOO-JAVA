package model;

import java.io.Serializable;

import model.dao.DaoItem;

public class Transporte implements Serializable {
		
	//
	//ATRIBUTOS
	//
	private int id;
	private String dataSaida;
	private String dataChegada;
	private String situacaoCadastro;
	
	//
	//ATRIBUTOS DE RELACIONAMENTO
	//
	private Armazem origem;
	private Armazem destino;
	
	//
	//MÉTODOS
	//
	public Transporte (String dataSaida, String dataChegada, String situacaoCadastro, Armazem origem, Armazem destino) throws ModelException {
		super();
		this.setId();
		this.setDataSaida(dataSaida);
		this.setDataChegada(dataChegada);
		this.cadastrarTransporte();
		this.setOrigem(origem);
		this.setDestino(destino);
	}
	
	public int getId() {
		return this.id;
	}
	
	public String getDataSaida() {
		return this.dataSaida;
	}
	
	public String getDataChegada() {
		return this.dataChegada;
	}
	
	public String getSituacaoCadastro() {
		return situacaoCadastro;
	}
	
	public Armazem getOrigem() {
		return this.origem;
	}
	
	public Armazem getDestino() {
		return this.destino;
	}
		
	public void setId() {
		this.id = DaoItem.obterUltimoId() + 1;
	}
	
	public void setDataChegada(String dataChegada) throws ModelException {
		Transporte.validarData(dataChegada);
		this.dataChegada = dataChegada;
	}
	
	public void setDataSaida(String dataSaida) throws ModelException{
		Transporte.validarData(dataSaida);
		this.dataSaida = dataSaida;
	}
	
	public void setSituacaoCadastro(String situacaoCadastro) throws ModelException {
		Transporte.validarSituacaoCadastro(situacaoCadastro);
		this.situacaoCadastro = situacaoCadastro;
	}
	
	public void setOrigem(Armazem origem) throws ModelException {
		Transporte.validarOrigem(origem);
		this.origem = origem;
	}
	
	public void setDestino(Armazem destino) throws ModelException {
		Transporte.validarDestino(destino);
		this.destino = destino;
	}
	
	public static void validarNome(String nome) throws ModelException {
		if (nome == null || nome.length() == 0)
			throw new ModelException("O nome não pode ser nulo!");
		for (int i = 0; i < nome.length(); i++) {
			char c = nome.charAt(i);
			if (!Character.isAlphabetic(c) && !Character.isSpaceChar(c) && c != '-')
				throw new ModelException("No nome, há um caracterer inválido '" + c + "' na posição " + i);
		}
	}
	
	public static void validarSituacaoCadastro(String situacaoCadastro) throws ModelException{
		if (situacaoCadastro == null || situacaoCadastro.length() == 0) {
			throw new ModelException("Situação de cadastro não pode ser nula.");
		}
	}
	
	public static void validarOrigem(Armazem origem) throws ModelException{
		if (origem == null) {
			throw new ModelException("Origem não pode ser nula.");
		}
	}
	
	public static void validarDestino(Armazem destino) throws ModelException{
		if (destino == null) {
			throw new ModelException("Destino não pode ser nulo.");
		}
	}
	
	public static void validarData(String dateStr) throws ModelException {
        if (dateStr == null || !dateStr.matches("\\d{2}/\\d{2}/\\d{4}")) {
        	throw new ModelException("Data não pode ser nula.");
        }
        
        try {
            String[] parts = dateStr.split("/");
            int dia = Integer.parseInt(parts[0]);
            int mes = Integer.parseInt(parts[1]);
            int ano = Integer.parseInt(parts[2]);
            
            if (ano < 1900 || mes < 1 || mes > 12 || dia < 1 || dia > 31) {
            	throw new ModelException("Data Inválida.");
            }
            
        } catch (NumberFormatException e) {
        	throw new ModelException("Data inválida.");
        }
    }
	
	public void cadastrarTransporte() throws ModelException {
		this.setSituacaoCadastro("Análise");
	}
	
	public void reprovarTransporte() throws ModelException {
		this.setSituacaoCadastro("Reprovado");
	}
	
	public void reverTransporte() throws ModelException{
		this.setSituacaoCadastro("Revisto");
	}
	
	public void recondicionarTransporte() throws ModelException{
		this.setSituacaoCadastro("Análise");
	}
	
	public void aprovarTransporte() throws ModelException{
		this.setSituacaoCadastro("Disponível para envio");
	}
	
	public void agendarTransporte() throws ModelException{
		this.setSituacaoCadastro("Agendado para transporte");
	}

	public void transportar() throws ModelException{
		this.setSituacaoCadastro("Em transito");
	}
	
	public void entregar() throws ModelException{
		this.setSituacaoCadastro("Entregue");
	}

}

package model.dao;

import model.Armazem;

public class DaoArmazem {
	//
	// CONSTANTES
	//
	final public static int TAM_INICIAL_ELEMENTOS = 5;
	final public static int FATOR_CRESCIMENTO = 3;
	final public static int NAO_ESTA_PRESENTE = -1;

	//
	// ATRIBUTOS
	//
	private static int numElementos = 0;
	private static Armazem[] arrayDeElementos = new Armazem[TAM_INICIAL_ELEMENTOS];
	
	//
	// MÉTODOS
	// 
	public DaoArmazem() {
		super();
	}
	
	/**
	 * Inclui um novo Armazem no array de elementos do Dao
	 */
	public boolean incluir(Armazem novo) {
		if(novo == null)
			return false;
		
		//Evita Duplicidade Diretamente no DAO
		if(obterArmazemPeloNome(novo.getNome()) !=null)
			return false;
		if(obterArmazemPelaId(novo.getId()) !=null)
			return false;
		
		int tamanho = DaoArmazem.arrayDeElementos.length;
		if(DaoArmazem.numElementos == tamanho) {
			
			Armazem[] novoArray = new Armazem[tamanho + FATOR_CRESCIMENTO];
			
			for(int i = 0; i < tamanho; i++)
				novoArray[i] = DaoArmazem.arrayDeElementos[i];
			 
			DaoArmazem.arrayDeElementos = novoArray;
		}
		
		DaoArmazem.arrayDeElementos[ DaoArmazem.numElementos ] = novo;
		DaoArmazem.numElementos++;
		return true;		
	}
	
	
	/**
	 * Altera um Armazem no array de elementos do Dao. Não será preciso
	 * realizar nada específico, pois o objeto já deverá estar presente
	 * no array
	 */
	public boolean alterar(Armazem empAlterado) {
		if(this.posicaoDe(empAlterado) == NAO_ESTA_PRESENTE)
			return false;		
		return true;		
	}
	
	/**
	 * Informa a posição do objeto no arrayDeElementos. Se não estiver
	 * presente, vamos retornar -1 (NAO_ESTA_PRESENTE)
	 */
	public int posicaoDe(Armazem e) {
		for(int i = 0; i < DaoArmazem.numElementos; i++)
			if(DaoArmazem.arrayDeElementos[i] == e)
				return i;
		return -1;
	}
	
	
	public boolean remover(Armazem ex) {
		int pos;
		// Varrendo o arrayDeElementos para sabermos em que posição
		// o objeto apontado por 'ex' está
		for(pos = 0; pos < DaoArmazem.numElementos; pos++) 
			if(DaoArmazem.arrayDeElementos[pos] == ex) 
				break;
		// Se pos é igual ao numElementos, é porque o objeto apontado
		// por 'ex' não está no arrayDeElementos, logo retornamos false
		if(pos == DaoArmazem.numElementos)
			return false;
		// Deslocando os elementos que estão à frente, uma posição para trás
		for(int i = pos; i < DaoArmazem.numElementos-1; i++)
			DaoArmazem.arrayDeElementos[i] = DaoArmazem.arrayDeElementos[i++];  
		// Colocando null na antiga última posição
		DaoArmazem.arrayDeElementos[numElementos - 1] = null;
		// Decrementando o número de elementos do Dao
		DaoArmazem.numElementos--;
		// retornamos true, informando que efetuamos a operação
		return true;
	}
	
	public Armazem obterArmazemPelaId(int id) {
		// Para cada Armazem presente dentro do array de elementos
		for(int i = 0; i < DaoArmazem.numElementos; i++) {
			int idDoArmazem = DaoArmazem.arrayDeElementos[i].getId();
			if(idDoArmazem == id)
				return DaoArmazem.arrayDeElementos[i];
		}
		return null;
	}
	
	public static int obterUltimoId() {
		for (int i = 0; i < DaoArmazem.numElementos; i++) {
			if(DaoArmazem.arrayDeElementos[i] != null && i == DaoArmazem.numElementos) {
				return DaoArmazem.arrayDeElementos[i].getId();
			}
			else if(DaoArmazem.arrayDeElementos[i] == null && i != 0) {
				return DaoArmazem.arrayDeElementos[i-1].getId();
			}
		}
		return 0;
	}


	public Armazem obterArmazemPeloNome(String nome) {
		for(int i = 0; i < DaoArmazem.numElementos; i++) {
			String nomeDoArmazem = DaoArmazem.arrayDeElementos[i].getNome();
			if(nomeDoArmazem.equals(nome))
				return DaoArmazem.arrayDeElementos[i];
		}
		return null;
	}
	

	public static Armazem[] obterTodos() {
		return DaoArmazem.arrayDeElementos;
	}
	
	
	static void recuperarTodos(Armazem[] array) {
		DaoArmazem.arrayDeElementos = array;
		for(numElementos = 0; numElementos < array.length; numElementos++)
			if(array[numElementos] == null)
				break;
	}
}

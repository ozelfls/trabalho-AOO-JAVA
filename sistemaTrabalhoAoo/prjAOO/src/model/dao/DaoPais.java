package model.dao;

import model.Pais;

public class DaoPais {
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
	private static Pais[] arrayDeElementos = new Pais[TAM_INICIAL_ELEMENTOS];
	
	//
	// MÉTODOS
	// 
	public DaoPais() {
		super();
	}
	
	/**
	 * Inclui um novo Pais no array de elementos do Dao
	 */
	public boolean incluir(Pais novo) {
		if(novo == null)
			return false;
		
		//Evita Duplicidade Diretamente no DAO
		if(obterPaisPeloNome(novo.getNome()) !=null)
			return false;
		if(obterPaisPelaId(novo.getId()) !=null)
			return false;
		
		int tamanho = DaoPais.arrayDeElementos.length;
		if(DaoPais.numElementos == tamanho) {
			
			Pais[] novoArray = new Pais[tamanho + FATOR_CRESCIMENTO];
			
			for(int i = 0; i < tamanho; i++)
				novoArray[i] = DaoPais.arrayDeElementos[i];
			 
			DaoPais.arrayDeElementos = novoArray;
		}
		
		DaoPais.arrayDeElementos[ DaoPais.numElementos ] = novo;
		DaoPais.numElementos++;
		return true;		
	}
	
	
	/**
	 * Altera um Pais no array de elementos do Dao. Não será preciso
	 * realizar nada específico, pois o objeto já deverá estar presente
	 * no array
	 */
	public boolean alterar(Pais empAlterado) {
		if(this.posicaoDe(empAlterado) == NAO_ESTA_PRESENTE)
			return false;		
		return true;		
	}
	
	/**
	 * Informa a posição do objeto no arrayDeElementos. Se não estiver
	 * presente, vamos retornar -1 (NAO_ESTA_PRESENTE)
	 */
	public int posicaoDe(Pais e) {
		for(int i = 0; i < DaoPais.numElementos; i++)
			if(DaoPais.arrayDeElementos[i] == e)
				return i;
		return -1;
	}
	
	
	public boolean remover(Pais ex) {
		int pos;
		// Varrendo o arrayDeElementos para sabermos em que posição
		// o objeto apontado por 'ex' está
		for(pos = 0; pos < DaoPais.numElementos; pos++) 
			if(DaoPais.arrayDeElementos[pos] == ex) 
				break;
		// Se pos é igual ao numElementos, é porque o objeto apontado
		// por 'ex' não está no arrayDeElementos, logo retornamos false
		if(pos == DaoPais.numElementos)
			return false;
		// Deslocando os elementos que estão à frente, uma posição para trás
		for(int i = pos; i < DaoPais.numElementos-1; i++)
			DaoPais.arrayDeElementos[i] = DaoPais.arrayDeElementos[i++];  
		// Colocando null na antiga última posição
		DaoPais.arrayDeElementos[numElementos - 1] = null;
		// Decrementando o número de elementos do Dao
		DaoPais.numElementos--;
		// retornamos true, informando que efetuamos a operação
		return true;
	}
	
	public Pais obterPaisPelaId(int id) {
		// Para cada Pais presente dentro do array de elementos
		for(int i = 0; i < DaoPais.numElementos; i++) {
			int idDoPais = DaoPais.arrayDeElementos[i].getId();
			if(idDoPais == id)
				return DaoPais.arrayDeElementos[i];
		}
		return null;
	}
	
	public static int obterUltimoId() {
		for (int i = 0; i < DaoPais.numElementos; i++) {
			if(DaoPais.arrayDeElementos[i] != null && i == DaoPais.numElementos) {
				return DaoPais.arrayDeElementos[i].getId();
			}
			else if(DaoPais.arrayDeElementos[i] == null && i != 0) {
				return DaoPais.arrayDeElementos[i-1].getId();
			}
		}
		return 0;
	}

	public Pais obterPaisPeloNome(String nome) {
		for(int i = 0; i < DaoPais.numElementos; i++) {
			String nomeDoPais = DaoPais.arrayDeElementos[i].getNome();
			if(nomeDoPais.equals(nome))
				return DaoPais.arrayDeElementos[i];
		}
		return null;
	}
	

	public static Pais[] obterTodos() {
		return DaoPais.arrayDeElementos;
	}
	
	
	static void recuperarTodos(Pais[] array) {
		DaoPais.arrayDeElementos = array;
		for(numElementos = 0; numElementos < array.length; numElementos++)
			if(array[numElementos] == null)
				break;
	}
}

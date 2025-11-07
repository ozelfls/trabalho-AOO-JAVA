package model.dao;

import model.Cidade;

public class DaoCidade {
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
	private static Cidade[] arrayDeElementos = new Cidade[TAM_INICIAL_ELEMENTOS];
	
	//
	// MÉTODOS
	// 
	public DaoCidade() {
		super();
	}
	
	/**
	 * Inclui um novo Cidade no array de elementos do Dao
	 */
	public boolean incluir(Cidade novo) {
		if(novo == null)
			return false;
		
		//Evita Duplicidade Diretamente no DAO
		if(obterCidadePeloNome(novo.getNome()) !=null)
			return false;
		if(obterCidadePelaId(novo.getId()) !=null)
			return false;
		
		int tamanho = DaoCidade.arrayDeElementos.length;
		if(DaoCidade.numElementos == tamanho) {
			
			Cidade[] novoArray = new Cidade[tamanho + FATOR_CRESCIMENTO];
			
			for(int i = 0; i < tamanho; i++)
				novoArray[i] = DaoCidade.arrayDeElementos[i];
			 
			DaoCidade.arrayDeElementos = novoArray;
		}
		
		DaoCidade.arrayDeElementos[ DaoCidade.numElementos ] = novo;
		DaoCidade.numElementos++;
		return true;		
	}
	
	
	/**
	 * Altera um Cidade no array de elementos do Dao. Não será preciso
	 * realizar nada específico, pois o objeto já deverá estar presente
	 * no array
	 */
	public boolean alterar(Cidade empAlterado) {
		if(this.posicaoDe(empAlterado) == NAO_ESTA_PRESENTE)
			return false;		
		return true;		
	}
	
	/**
	 * Informa a posição do objeto no arrayDeElementos. Se não estiver
	 * presente, vamos retornar -1 (NAO_ESTA_PRESENTE)
	 */
	public int posicaoDe(Cidade e) {
		for(int i = 0; i < DaoCidade.numElementos; i++)
			if(DaoCidade.arrayDeElementos[i] == e)
				return i;
		return -1;
	}
	
	
	public boolean remover(Cidade ex) {
		int pos;
		// Varrendo o arrayDeElementos para sabermos em que posição
		// o objeto apontado por 'ex' está
		for(pos = 0; pos < DaoCidade.numElementos; pos++) 
			if(DaoCidade.arrayDeElementos[pos] == ex) 
				break;
		// Se pos é igual ao numElementos, é porque o objeto apontado
		// por 'ex' não está no arrayDeElementos, logo retornamos false
		if(pos == DaoCidade.numElementos)
			return false;
		// Deslocando os elementos que estão à frente, uma posição para trás
		for(int i = pos; i < DaoCidade.numElementos-1; i++)
			DaoCidade.arrayDeElementos[i] = DaoCidade.arrayDeElementos[i++];  
		// Colocando null na antiga última posição
		DaoCidade.arrayDeElementos[numElementos - 1] = null;
		// Decrementando o número de elementos do Dao
		DaoCidade.numElementos--;
		// retornamos true, informando que efetuamos a operação
		return true;
	}
	
	public Cidade obterCidadePelaId(int id) {
		// Para cada Cidade presente dentro do array de elementos
		for(int i = 0; i < DaoCidade.numElementos; i++) {
			int idDoCidade = DaoCidade.arrayDeElementos[i].getId();
			if(idDoCidade == id)
				return DaoCidade.arrayDeElementos[i];
		}
		return null;
	}
	
	public static int obterUltimoId() {
		for (int i = 0; i < DaoCidade.numElementos; i++) {
			if(DaoCidade.arrayDeElementos[i] != null && i == DaoCidade.numElementos) {
				return DaoCidade.arrayDeElementos[i].getId();
			}
			else if(DaoCidade.arrayDeElementos[i] == null && i != 0) {
				return DaoCidade.arrayDeElementos[i-1].getId();
			}
		}
		return 0;
	}


	public Cidade obterCidadePeloNome(String nome) {
		for(int i = 0; i < DaoCidade.numElementos; i++) {
			String nomeDoCidade = DaoCidade.arrayDeElementos[i].getNome();
			if(nomeDoCidade.equals(nome))
				return DaoCidade.arrayDeElementos[i];
		}
		return null;
	}
	

	public static Cidade[] obterTodos() {
		return DaoCidade.arrayDeElementos;
	}
	
	
	static void recuperarTodos(Cidade[] array) {
		DaoCidade.arrayDeElementos = array;
		for(numElementos = 0; numElementos < array.length; numElementos++)
			if(array[numElementos] == null)
				break;
	}
}

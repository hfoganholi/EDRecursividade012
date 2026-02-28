/*
 * Exercicio de Recursividade, inversão de valores dentro de um vetor
 * versao 1.0
 * 28/02/2026
 * Por Henrique Foganholi de Oliveira
 */

package controller;

public class InversaoPosicoesVetorController  {

	public InversaoPosicoesVetorController() {
		super();
	}

	// Método recursivo que inverte o vetor
	public void inverterVetor(int[] vetor, int inicio, int fim) {
		// Condição de parada: se o índice de início for maior ou igual ao de fim,
		// chegamos ao meio do vetor. Não há mais o que inverter.
		if (inicio >= fim) {
			return; 
		}
		
		// Passo 1: Trocar os valores das posições 'inicio' e 'fim'
		int variavelAuxiliar = vetor[inicio];
		vetor[inicio] = vetor[fim];
		vetor[fim] = variavelAuxiliar;
		
		// Passo 2: Chamada recursiva avançando o início e recuando o fim
		inverterVetor(vetor, inicio + 1, fim - 1);
	}
}


/*
 * Exercicio de Recursividade, inversão de valores dentro de um vetor
 * versao 1.0
 * 28/02/2026
 * Por Henrique Foganholi de Oliveira
 */

package view;
import controller.InversaoPosicoesVetorController;
import javax.swing.JOptionPane;
import java.util.Arrays; // Importante para formatar o vetor em texto facilmente

public class Principal {

	public static void main(String[] args) {
		InversaoPosicoesVetorController ctrl = new InversaoPosicoesVetorController();
		
		// Criando um vetor de teste
		int[] meuVetor = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100, 110};
		
		// Guardando o texto de como o vetor era antes
		String textoAntes = "Vetor Original: " + Arrays.toString(meuVetor);
		
		// Chamando a recursão:
		// O início é o índice 0. O fim é o tamanho do vetor - 1 (índice 5, neste caso).
		ctrl.inverterVetor(meuVetor, 0, meuVetor.length - 1);
		
		// Guardando o texto de como o vetor ficou depois
		String textoDepois = "Vetor Invertido: " + Arrays.toString(meuVetor);
		
		// Exibindo os dois na mesma janela
		JOptionPane.showMessageDialog(null, textoAntes + "\n\n" + textoDepois);
	}
}
package com.hfoganholi.ordenacao;

public class BubbleSort {
	public static void ordenar(int[] vetor) {
		int tamanho = vetor.length;
        // Dinâmica da ordenação 
		System.out.println("--- Movimentação do Bubble Sort ---");
		for (int i = 0; i < tamanho; i++) {
			System.out.println("Rodada #: " + (i + 1));
			for (int j = 0; j < tamanho - 1; j++) {
                if (vetor[j] > vetor[j + 1]) {
                	int aux = vetor[j];
                	vetor[j] = vetor[j + 1];
                	vetor[j + 1] = aux;
                }
        	}
			// Imprime o vetor após cada rodada
        	for (int valor : vetor) {
        		System.out.print(valor + " ");
        	}
        	System.out.println(); // Nova linha
		}
		System.out.println("--- Fim da Movimentação ---");
	}
}

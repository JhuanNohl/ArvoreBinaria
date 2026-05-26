package br.faseh.edaa.arvore;

/**
 * Classe que representa a árvore binária.
 */
public class ArvoreBinaria {

    private NoBinario raiz;

    public void inserir(NoBinario novoNo) {
        if (novoNo == null) {
            return;
        }

        if (raiz == null) {
            raiz = novoNo;
        } else {
            inserirRecursivo(raiz, novoNo);
        }
    }

    private void inserirRecursivo(NoBinario noAtual, NoBinario novoNo) {
        if (novoNo.getNumero() < noAtual.getNumero()) {
            if (noAtual.getEsquerda() == null) {
                noAtual.setEsquerda(novoNo);
            } else {
                inserirRecursivo(noAtual.getEsquerda(), novoNo);
            }
        } else {
            if (noAtual.getDireita() == null) {
                noAtual.setDireita(novoNo);
            } else {
                inserirRecursivo(noAtual.getDireita(), novoNo);
            }
        }
    }

    public void imprimirEmOrdem() {
        imprimirEmOrdemRecursivo(raiz);
        System.out.println();
    }

    private void imprimirEmOrdemRecursivo(NoBinario noAtual) {
        if (noAtual != null) {
            imprimirEmOrdemRecursivo(noAtual.getEsquerda());
            System.out.print(noAtual.getNumero() + " ");
            imprimirEmOrdemRecursivo(noAtual.getDireita());
        }
    }
}
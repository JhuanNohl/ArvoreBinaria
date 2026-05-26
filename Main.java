package br.faseh.edaa.arvore;

public class Main {

    public static void main(String[] args) {
        ArvoreBinaria arvore = new ArvoreBinaria();

        arvore.inserir(new NoBinario(50));
        arvore.inserir(new NoBinario(30));
        arvore.inserir(new NoBinario(70));
        arvore.inserir(new NoBinario(20));
        arvore.inserir(new NoBinario(40));
        arvore.inserir(new NoBinario(60));
        arvore.inserir(new NoBinario(80));

        System.out.println("Elementos da árvore em ordem:");
        arvore.imprimirEmOrdem();
    }
}
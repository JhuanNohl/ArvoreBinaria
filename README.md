# FASEH Árvore Binária

Atividade acadêmica desenvolvida em Java com base no projeto `FASEH_arvorebinaria`.

## Objetivo

Implementar a inserção de elementos em uma árvore binária utilizando recursividade.

## Arquivos alterados

- `NoBinario.java`
- `ArvoreBinaria.java`
- `Main.java`

## Implementação

A classe `ArvoreBinaria` possui o método público `inserir`, que recebe um novo nó e o adiciona à árvore.

A inserção é feita por meio de um método privado recursivo, comparando o valor do novo nó com o valor do nó atual:

- Valores menores são inseridos à esquerda.
- Valores maiores ou iguais são inseridos à direita.

Também foi criado um método de impressão em ordem para testar a estrutura da árvore.

## Exemplo de saída

```text
Elementos da árvore em ordem:
20 30 40 50 60 70 80

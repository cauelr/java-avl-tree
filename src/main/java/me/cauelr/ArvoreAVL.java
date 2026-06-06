package me.cauelr;

public class ArvoreAVL {
    private Node raiz;


    /*
         Insere um novo valor na árvore AVL.
    */
    public void inserir(int valor){
        raiz = recursivoInserir(raiz, valor);
    }

    /*
        Percorre pela árvore para inserir um novo nó com o valor passado.
        Depois de fazer todos os caminhos e inserir o novo nó atualiza a altura do nó e faz o balanceamento.
    */
    private Node recursivoInserir(Node node, int valor){
        // CASO BASE: lugar vazio encontrado, cria e retorna o novo nó
        if(node == null)
            return new Node(valor);
        // Desce à esquerda se valor menor, direita se maior
        if(valor < node.getValor()) 
            node.setEsquerda(recursivoInserir(node.getEsquerda(), valor)); 
        else if(valor > node.getValor())
            node.setDireita(recursivoInserir(node.getDireita(), valor));
        else{
            return node; // duplicata, ignora
        }
        node.setAltura(1 + Math.max(altura(node.getEsquerda()), altura(node.getDireita())));
        return balancear(node);
    }

    /*
        Percorre pela árvore buscando o nó com o valor passado.
        Ao encontrá-lo, verifica um dos 3 casos:
    
        1º Folha (sem filhos): remove o nó retornando null.
        2º Um filho: retorna o filho diretamente, substituindo o nó removido.
        3º Dois filhos: encontra o maior nó da sub-árvore esquerda (substituto),
        copia seu valor para o nó atual e remove o substituto na sub-árvore esquerda.
    
        Após a remoção, atualiza a altura e rebalanceia a árvore.
    */
    public void remover(int valor){
        raiz = recursivoRemover(raiz, valor);
    }

    private Node recursivoRemover(Node node, int valor){
        if(node == null) // Valor não encontrado ou árvore vazia
            return null;

        if(valor < node.getValor())
            node.setEsquerda(recursivoRemover(node.getEsquerda(), valor));
        else if(valor > node.getValor())
            node.setDireita(recursivoRemover(node.getDireita(), valor));
        else{
            if(node.getDireita() == null && node.getEsquerda() == null) // É uma folha?
                return null;
            else if(node.getEsquerda() != null && node.getDireita() == null) // Tem filho a esquerda?
                return node.getEsquerda();
            else if(node.getDireita() != null && node.getEsquerda() == null) // Tem filho a direita?
                return node.getDireita();
            else{ // Tem filhos a esquerda e a direita?
                Node substituto = maiorNode(node.getEsquerda());
                node.setValor(substituto.getValor());
                node.setEsquerda(recursivoRemover(node.getEsquerda(), substituto.getValor()));
            }
        }
        node.setAltura(1 + Math.max(altura(node.getEsquerda()), altura(node.getDireita())));
        return balancear(node);
    }

    /*
        Método auxiliar para retornar o maior de uma determinada sub-árvore.
    */
    private Node maiorNode(Node node){
        while(node.getDireita() != null)
            node = node.getDireita();
        return node;
    }

    /*
        Percorre pela Árvore retornando os valores dos nós que são percorridos,
        No final informa se o valor foi encontrado ou não.
    */
    public void buscar(int valor){
        recursivoBuscar(raiz, valor);
    }
    private void recursivoBuscar(Node node, int valor){
        if(node == null){
            System.out.println("Valor não encontrado!");
            return;
        }
        System.out.println(node.getValor());
        if(valor < node.getValor())
            recursivoBuscar(node.getEsquerda(), valor);
        else if(valor > node.getValor())
            recursivoBuscar(node.getDireita(), valor);
        else{
            System.out.println("Valor " + valor + " encontrado!");
        }
        
    }

    /*
        Imprime os valores da árvore Em Ordem:
        Esq -> Raiz -> Dir
    */
   public void emOrdem(){
        recursivoEmOrdem(raiz);
   }
    private void recursivoEmOrdem(Node node){
        if(node == null) return;

        recursivoEmOrdem(node.getEsquerda()); // Esquerda
        System.out.println(node.getValor()); // Raiz
        recursivoEmOrdem(node.getDireita()); // Direita
    }

    /*
        Imprime os valores da árvore Pré-Ordem:
        Raiz -> Esq -> Dir
    */
   public void preOrdem(){
        recursivoPreOrdem(raiz);
   }
    private void recursivoPreOrdem(Node node){
        if(node == null) return;
        System.out.println(node.getValor());
        recursivoPreOrdem(node.getEsquerda());
        recursivoPreOrdem(node.getDireita());
    }

    /*
        Imprime os valores da árvore Pós-Ordem:
        Esq -> Dir -> Raiz
    */
   public void posOrdem(){
    recursivoPosOrdem(raiz);
   }
    private void recursivoPosOrdem(Node node){
        if(node == null) return;
        recursivoPosOrdem(node.getEsquerda());
        recursivoPosOrdem(node.getDireita());
        System.out.println(node.getValor());
    }

    /*
        Método que valida e retorna a altura do nó.
    */
    private int altura(Node node){
        if(node == null) return -1;
        return node.getAltura();
    }
    /*
        Método que retorna o valor do Fator de Balanceamento -
        FB(nó) = altura(sub-árvore à esquerda(nó)) - altura(sub-árvore à direita(nó)).
    */
    private int fatorBalanceamento(Node node){
        return altura(node.getEsquerda()) - altura(node.getDireita());
    }

    /*
        Verifica, baseado no fator de balanceamento,
        se a árvore está pendendo mais para a direita ou esquerda.
        Caso estiver pendendo mais para um lado,
        efetua o balanceamento da árvore e a retorna balanceada.
        Retorna o nó balanceado (pode ser uma nova raiz após rotação).
    */
    private Node balancear(Node node){
        int fb = fatorBalanceamento(node);

        // Caso LL: fb > 1 e filho esquerdo também pesado à esquerda.
        if(fb > 1 && fatorBalanceamento(node.getEsquerda()) >= 0)
            return rotacaoDireita(node);
        // Caso RR: fb < -1 e filho direito também pesado à direita
        if(fb < -1 && fatorBalanceamento(node.getDireita()) <= 0)
            return rotacaoEsquerda(node);
        // Caso LR: fb > 1 mas filho esquerdo pesado à direita
        if(fb > 1 && fatorBalanceamento(node.getEsquerda()) < 0){
            node.setEsquerda(rotacaoEsquerda(node.getEsquerda())); // "Pega o filho esquerdo de node, rotaciona ele para a esquerda, e salva o resultado como novo filho esquerdo de node."
            return rotacaoDireita(node);
        }
        // Caso RL: fb < -1 mas filho direito pesado à esquerda
        if(fb < -1 && fatorBalanceamento(node.getDireita()) > 0){
            node.setDireita(rotacaoDireita(node.getDireita())); // "Pega o filho direito de node, rotaciona ele para a direita, e salva o resultado como novo filho direito de node."
            return rotacaoEsquerda(node);
        }

        return node;
    }

    /* 
        Métodos de Rotação:

        1º Armazena as referências:
        newRoot = nova raiz da sub-árvore após a rotação
        migratingChild = filho esquerdo (ou direito) de newRoot, que migrará para filho direito (ou esquerdo) de node
        2º Redireciona os ponteiros
        3º Atualiza as alturas — primeiro 'node' (que desceu e virou filho), 
        depois 'newRoot' (que subiu e virou pai), pois a altura do pai
        depende da altura do filho já atualizado.
        4º Retorna a nova raiz da árvore.

    */

    private Node rotacaoEsquerda(Node node){
     Node newRoot = node.getDireita();
     Node migratingChild = newRoot.getEsquerda();

     newRoot.setEsquerda(node);
     node.setDireita(migratingChild);

     node.setAltura(1 + Math.max(altura(node.getEsquerda()), altura(node.getDireita())));
     newRoot.setAltura(1 + Math.max(altura(newRoot.getEsquerda()), altura(newRoot.getDireita())));

     return newRoot;
    }

    private Node rotacaoDireita(Node node){
        Node newRoot = node.getEsquerda();
        Node migratingChild = newRoot.getDireita();

        newRoot.setDireita(node);
        node.setEsquerda(migratingChild);

        node.setAltura(1 + Math.max(altura(node.getEsquerda()), altura(node.getDireita())));
        newRoot.setAltura(1 + Math.max(altura(newRoot.getEsquerda()), altura(newRoot.getDireita())));

        return newRoot;
        
    }
    /*
        Método para imprimir a árvoreAVL.

        1º Wrapper públic - A raiz é impressa separado pois ela não tem prefixo.
        2º Método recursivo:
            node -> nó atual;
            prefix -> espaçamento acumulado dos níveis anteriores;
            isRight -> é filho direito ou esquerdo?
    */
    public void imprimirArvore(){
        if(raiz == null){
            System.out.println("Árvore vazia!");
            return;
        }
        System.out.println(raiz.getValor());
        recursivoImprimirArvore(raiz.getEsquerda(), "", false);
        recursivoImprimirArvore(raiz.getDireita(), "", true);
    }
    private void recursivoImprimirArvore(Node node, String prefix, boolean isRight){
        if(node == null) return;

        System.out.println(prefix + (isRight ? "└── D: " : "├── E: ") + node.getValor());
        recursivoImprimirArvore(node.getEsquerda(), prefix + "│   ", false); // 4 chars
        recursivoImprimirArvore(node.getDireita(), prefix + "    ", true);   // 4 chars
    }
}


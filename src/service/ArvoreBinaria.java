package service;
import model.No;

public class ArvoreBinaria {
    No raiz;

    public void inserir(int dado){

        if(raiz==null){
            raiz = new No();
            raiz.setDado(dado);
        }
        else{
            No atual = raiz;
            //Criação de um nó para o valor a ser adicionado
            No aux = new No();
            aux.setDado(dado);
            while(atual != null) {
                if(dado < atual.getDado()){
                    //vai pra esquerda do no atual;
                    if(atual.getEsquerda() == null){
                        //insere o auxiliar criado anteriormente na arvore
                        atual.setEsquerda(aux);
                        //termina o loop
                        return;
                    }else{
                        atual = atual.getEsquerda();
                    }
                }else{
                    //vai pra direita do no atual;
                    if(atual.getDireita() == null){
                        //insere o auxiliar criado anteriormente na arvore
                        atual.setDireita(aux);
                        //termina o loop
                        return;
                    }else{
                        atual = atual.getDireita();
                    }
                }
            }
        }
    }
    //Percorrer:
    //In-Order
    //Metodo externo
    public void inOrder(){
        inOrder(raiz);
    }
    //Metodo recursivo
    public void inOrder(No atual){
        if(atual != null){
            inOrder(atual.getEsquerda());
            System.out.print(atual.getDado() + " ");
            inOrder(atual.getDireita());
        }
    }

    //Pre-Order
    //Metodo externo
    public void preOrder(){
        preOrder(raiz);
    }
    //Metodo recursivo
    public void preOrder(No atual){
        if(atual != null){
            System.out.print(atual.getDado() + " ");
            preOrder(atual.getEsquerda());
            preOrder(atual.getDireita());
        }
    }

    //Post-Order
    //Metodo externo
    public void postOrder(){
        postOrder(raiz);
    }
    //Metodo recursivo
    public void postOrder(No atual){
        if(atual != null){
            postOrder(atual.getEsquerda());
            postOrder(atual.getDireita());
            System.out.print(atual.getDado() + " ");
        }
    }

    //Busca
    public void busca(int dado){
        No atual = raiz;
        while(atual != null){
            if(atual.getDado()== dado){
                System.out.println("O valor "+dado+" foi encontrado na árvore");
                return;
            }else{
                if(dado < atual.getDado()){
                    atual = atual.getEsquerda();
                }else{
                    atual = atual.getDireita();
                }
            }
        }
        //o valor não foi encontrado
        System.out.println("O valor "+dado+" não foi encontrado na arvore");
    }
    //Contar Nós da árvore
    //metodo exertno
    public int contarNos(){
        return contarNos(raiz);
    }
    //metodo recursivo
    public int contarNos(No atual){
        //caso vazio
        if(atual == null){
            return 0;
        }
        return 1
                //chama o própio metodo para contar os da esquerda e da direita
                + contarNos(atual.getEsquerda())
                + contarNos(atual.getDireita());
    }
    //Ver Altura da árvore
    //metodo externo
    public int altura(){
        return altura(raiz);
    }
    //metodo recursivo
    public int altura(No atual){
        if(atual == null){
            return 0;
        }
        //define variávis que vão chamar o propio metodo
        int esquerda = altura(atual.getEsquerda());
        int direita = altura(atual.getDireita());
        if(esquerda > direita){
            return 1 + esquerda;
        }else{
            return 1 + direita;
        }
    }

    //REMOVER
    //Metodo externo
    public void remover(int dado){
        raiz = remover(raiz, dado);
    }
    //Metodo recursivo
    private No remover(No atual, int dado){
        if(atual == null){
            return null;
        }
        if(dado < atual.getDado()){
            atual.setEsquerda(
                    remover(atual.getEsquerda(), dado)
            );
        }else if(dado > atual.getDado()){
            atual.setDireita(
                    remover(atual.getDireita(), dado)
            );
        }else{
            //Se folha
            if(atual.getEsquerda() == null &&
                    atual.getDireita() == null){

                return null;
            }
            //1 filho (direita)
            if(atual.getEsquerda() == null){
                return atual.getDireita();
            }
            //1 filho (esquerda)
            if(atual.getDireita() == null){
                return atual.getEsquerda();
            }
            //2 filhos
            No menor = menorValor(atual.getDireita());
            atual.setDado(menor.getDado());
            atual.setDireita(
                    remover(atual.getDireita(),
                            menor.getDado())
            );
        }

        return atual;
    }

    //Auxiliar do remover (pega menor da direita
    private No menorValor(No atual){
        while(atual.getEsquerda() != null){
            atual = atual.getEsquerda();
        }
        return atual;
    }

    //exibir estrutura da árvore
    //Metodo externo
    public void mostrarArvore(){
        mostrarArvore(raiz, 0);
    }
    //Metodo recursivo
    private void mostrarArvore(No atual, int nivel){
        if(atual != null){
            mostrarArvore(atual.getDireita(), nivel + 1);
            for(int i = 0; i < nivel; i++){
                System.out.print("    ");
            }
            System.out.println(atual.getDado());
            mostrarArvore(atual.getEsquerda(), nivel + 1);
        }
    }
}

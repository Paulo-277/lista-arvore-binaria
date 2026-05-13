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
}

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
}

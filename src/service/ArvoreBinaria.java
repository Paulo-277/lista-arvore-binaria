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
                        break;
                    }else{
                        atual = atual.getEsquerda();
                    }
                }else{
                    //vai pra direita do no atual;
                    if(atual.getDireita() == null){
                        //insere o auxiliar criado anteriormente na arvore
                        atual.setDireita(aux);
                        //termina o loop
                        break;
                    }else{
                        atual = atual.getDireita();
                    }
                }
            }
        }
    }
}

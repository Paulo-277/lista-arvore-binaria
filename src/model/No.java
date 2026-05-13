package model;

public class No {
    int dado;
    //esquerda é o menor valor
    No esquerda;
    //direita é o maior valor
    No direita;

    //setters
    public void setDado(int dado) {
        this.dado = dado;
    }
    public void setDireita(No direita) {
        this.direita = direita;
    }
    public void setEsquerda(No esquerda) {
        this.esquerda = esquerda;
    }

    //getters
    public int getDado(){
        return dado;
    }
    public No getDireita() {
        return direita;
    }
    public No getEsquerda() {
        return esquerda;
    }
}

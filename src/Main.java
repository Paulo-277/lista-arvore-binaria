import service.ArvoreBinaria;

public class Main {
    public static void main(String[] args){
        ArvoreBinaria arvore1 = new ArvoreBinaria();

        //inserção
        arvore1.inserir(50);
        arvore1.inserir(30);
        arvore1.inserir(70);
        arvore1.inserir(20);
        arvore1.inserir(40);
        arvore1.inserir(60);
        arvore1.inserir(80);

        //estrutura da árvore
        System.out.println("A Árvore:");
        arvore1.mostrarArvore();
        System.out.println("\n");

        //Os diferentes Percorer
        System.out.println("In-Order:");
        arvore1.inOrder();
        System.out.println("\n");

        System.out.println("Pre-Order:");
        arvore1.preOrder();
        System.out.println("\n");

        System.out.println("Post=Order");
        arvore1.postOrder();
        System.out.println("\n");

        //Contadores
        System.out.printf("Quantidade de Nós: %d\n",arvore1.contarNos());
        System.out.println();
        System.out.printf("Altura: %d\n",arvore1.altura());
        System.out.println();

        //Remover
        arvore1.remover(70);

        //Estrutura da árvore depois da remoção
        System.out.println("A Árvore:");
        arvore1.mostrarArvore();
        System.out.println("\n");

        System.out.println(":]");
    }
}

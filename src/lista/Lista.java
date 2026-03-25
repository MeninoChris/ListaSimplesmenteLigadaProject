package lista;

import modelo.Produto;

public class Lista {
    private No inicio, aux, atual;

    /**
     * Insere nó no final da lista simplesmente ligada
     * @param produto Produto
     */
    public void inserir(Produto produto) {
        // Quando a lista estiver vazia
        if(inicio == null){
            inicio=new No(produto, aux);
            aux=inicio;
        } else { // Quando a lista não estiver vazia
            atual = new No(produto, null);
            aux.setProx(atual);
            aux = atual;
        }
    }
    public void exibir() {
        No e = inicio;
        while (e != null) {
            System.out.println(e.getProduto());
            e = e.getProx();
        }
    }

    public Produto pesquisar(int id) {
        No e = inicio;

        while (e != null) {
            if (e.getProduto().getId() == id) {
                return e.getProduto();
            }
            e = e.getProx();
        }
        return null;
    }
    public boolean atualizar(int id, float preco) {
        No e = inicio;

        while (e != null) {
            if (e.getProduto().getId() == id) {
                e.getProduto().setPreco(preco);
                return true;
            }
            e = e.getProx();
        }
        return false;
    }
}

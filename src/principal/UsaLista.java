package principal;

import lista.Lista;
import modelo.Produto;

public class UsaLista {
    public static void main(String [] args){
        Lista lista = new Lista();

        lista.inserir(new Produto("Café", 40.34f));
        lista.inserir(new Produto("Azeite", 38.67f));

        lista.exibir();

        Produto p = lista.pesquisar(1);
        System.out.println("Encontrado: " + p);

        boolean atualizado = lista.atualizar(1, 50.0f);
        System.out.println("Atualizado: " + atualizado);

        lista.exibir();
    }
}

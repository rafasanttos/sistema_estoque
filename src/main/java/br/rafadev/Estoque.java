package br.rafadev;

import java.util.ArrayList;
import java.util.List;



public class Estoque {
   private List<Produtos> listaProdutos;



    public Estoque() {
        listaProdutos = new ArrayList<>();

    }

    public void addProduto(Produtos produto){
        listaProdutos.add(produto);
    }

    public void imprimirEstoque(){
        listaProdutos.forEach((produto)->{
            System.out.println(produto);
        });
    }

    public void imprimirPorCategoria(String categoria){

        List<Produtos> listaNova = listaProdutos.stream().filter(p->p.getCategoria().equalsIgnoreCase(categoria)).toList();
        listaNova.forEach((produtos -> {System.out.println(produtos);}));

    }



    public void quantidadeTotalEstoque(){
        Integer quantidadeTotal = listaProdutos.stream().map(produtos -> produtos.getQuantidade())
                .reduce(0,(a,b)->a+b);
                System.out.println(quantidadeTotal);
    }

    public double valorTotalEstoque(){
        Double valorEstoque = listaProdutos.stream().map(produtos -> produtos.getValor() * produtos.getQuantidade())
                .reduce(0.0,(a,b)->a+b);

        return valorEstoque;

    }

    public void venderProduto(String nome, int quantidade){
      listaProdutos.stream().filter(produtos -> produtos.getNome().equalsIgnoreCase(nome))
              .findFirst()
              .ifPresent(produto -> {
                  if(produto.getQuantidade() >=quantidade){
                      produto.setQuantidade(produto.getQuantidade() - quantidade);
                      System.out.println("Venda realizada com sucesso do item " +nome + " quant: "+ quantidade);

                  }else{
                      System.out.println("Estoque insuficiente");
                  }
              });


    }


}

package br.rafadev;


public class Main {
    public static void main(String[] args) {

        Estoque estoque1 = new Estoque();
        estoque1.addProduto(new Produtos("Geladeira",24,1245.45,"Eletrodoméstico"));
        estoque1.addProduto(new Produtos("Sofá",5,899.90,"Eletrodoméstico"));
        estoque1.addProduto(new Produtos("iPhone 15",3,6700.00,"Eletrônico"));
        estoque1.addProduto(new Produtos("Macbook Pro",5,12590,"Eletrônico"));

        estoque1.imprimirEstoque();
        System.out.println("Valor total do estooque "+estoque1.valorTotalEstoque());

        estoque1.venderProduto("Geladeira",2);
        estoque1.imprimirEstoque();
        System.out.println("Valor total do estoque "+estoque1.valorTotalEstoque());










    }


}


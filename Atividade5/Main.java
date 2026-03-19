package Atividade5;

public class Main {
    public static void main(String[] args){
        Produto p1 = new Produto();

        p1.setNome("PS5");
        p1.setPrecoCusto(2300);
        p1.setPrecoVenda(3500);
        p1.setQntEstoque(5);

        System.out.println("O lucro vai ser de: " + p1.lucroPresumido());
        p1.vender(4);
        System.out.println("PS5 em estoque: " + p1.getQntEstoque());
        p1.vender(2);

    }
}

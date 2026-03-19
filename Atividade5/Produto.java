package Atividade5;

public class Produto {
    private String nome;
    private double precoCusto;
    private double precoVenda;
    private int qntEstoque;

    public String getNome() {
        return nome;
    }
    
    public double getPrecoCusto() {
         return precoCusto;
    }

    public double getPrecoVenda() {
        return precoVenda;
    }

    public int getQntEstoque() {
        return qntEstoque;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPrecoCusto(double precoCusto) {
        this.precoCusto = precoCusto;
    }

    public void setPrecoVenda(double precoVenda) {
        this.precoVenda = precoVenda;
    }
    
    public void setQntEstoque(int qntEstoque) {
        this.qntEstoque = qntEstoque;
    }

    public double lucroPresumido(){
        return (precoVenda - precoCusto) * qntEstoque;
    }

    public void vender(int quantidade){
        if (quantidade > qntEstoque) {
            System.out.println("Não existe está quantia em estoque. ");
        } else { 
            qntEstoque -= quantidade;
            System.out.println("Venda Realizada com sucesso. ");
        }
    }
}

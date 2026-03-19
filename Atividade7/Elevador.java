package Atividade7;

public class Elevador {
    public int andarAtual;
    public double pesoAtual;
    public double pesoMaximo;

    public void entrar(double pesoPessoa){
        pesoAtual += pesoPessoa;

        if(pesoAtual > pesoMaximo){
            System.out.println("SobreCarga!");
        }
    }

    public void sair(double pesoPessoa){
        pesoAtual -= pesoPessoa;

        if(pesoAtual < 0){
            pesoAtual = 0;
        }
    }
}

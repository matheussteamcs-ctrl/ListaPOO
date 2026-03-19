package Atividade4;

public class Conta {
    private double saldo;
    private double limite;

    public void depositar(double valor){
        saldo += valor;
    }

    public void sacar(double valor){
        if(saldo + limite >= valor){
            saldo -= valor;
            System.out.println("saque realizado.");
        } else {
            System.out.println("saldo insuficiente");
        }
    }

    public void status(){
        System.out.println("Saldo: " + saldo);

        if(saldo < 0){
            System.out.println("com o uso do cheque especial");
        } else {
            System.out.println("não está usando cheque especial.");
        }
    }
}

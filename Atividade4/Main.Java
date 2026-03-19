package Atividade4;

public class Main {
    public static void main(String[] args) {
        Conta c1 = new Conta();

        c1.depositar(100);
        c1.sacar(50);
        c1.status();

        c1.sacar(200);
        c1.status();

        c1.sacar(500); 
    }
}
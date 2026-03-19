package Atividade1;

public class Main{
    public static void main(String[] args){
        Lampada l1 = new Lampada();

        l1.ligar();
        l1.meiaLuz();
        l1.status();

        l1.desligar();
        l1.luzAlta();
        l1.status();
    }
}
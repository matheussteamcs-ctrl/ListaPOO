package Atividade10;

public class BombaCombustivel {
    public String tipoCombustivel;
    public double valorLitro;
    public double quantidadeCombustivel;

    public void abastecerPorValor(double valor){
        double litros = valor / valorLitro;

        if(litros <= quantidadeCombustivel){
            quantidadeCombustivel -= litros;
            System.out.println("Abasteceu " + litros + " litros");
        } else {
            System.out.println("Combustivel insuficiente");
        }
    }

    public void abastecerPorLitro(double litros){
        double valor = litros * valorLitro;

        if(litros <= quantidadeCombustivel){
            quantidadeCombustivel -= litros;
            System.out.println("Total a ser pagar: " + valor);
        } else {
            System.out.println("Combustivel insuficiente");
        }
    }
}
package Atividade3;

public class Termometro {
    public double temperaturaAtual;


    public void aumentarTemp(double valor){
        if (valor > 0) {
            temperaturaAtual += valor;
        }else{
            System.out.println("o valor deve ser positivo.");
        }
    }

    public void diminuirTemp(double valor){
        if (valor > 0) {
            temperaturaAtual -= valor;
        }else{
            System.out.println("o valor deve ser positivo.");
        }
    }

    public void status(){
        System.out.println("A temperatura atual é de: " + temperaturaAtual + "° Graus Celsius. ");
    }

    public double Conversor(){
        return temperaturaAtual * 1.8 + 32;
    }
}

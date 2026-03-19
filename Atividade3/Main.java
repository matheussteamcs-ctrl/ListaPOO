package Atividade3;

public class Main {
    public static void main(String[] args) {
        
        Termometro t1 = new Termometro();

        t1.aumentarTemp(20);
        t1.aumentarTemp(10);
        t1.status();
        t1.diminuirTemp(5);
        t1.status();

        System.out.println("Convertido para Fahrenheit fica: " + t1.Conversor());
    }
}

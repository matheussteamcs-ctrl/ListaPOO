package Atividade1;

public class Lampada {
    private boolean ligada;
    private int potencia;

    public boolean getLigada() {
        return ligada;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setLigada(boolean ligada) {
        this.ligada = ligada;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia; 
    }

    public void ligar() {
        setLigada(true);
    }

    public void desligar() {
        setLigada(false);
    }

    public void meiaLuz() {
        setPotencia(50);
    }

    public void luzAlta() {
        setPotencia(100);
    }

    public void status() {
        if (getLigada()) {
            System.out.println("A lampada esta ligada.");
        } else {
            System.out.println("A lampada está desligada.");
        }
        System.out.println("E com potência de: " + getPotencia());
    }
}  
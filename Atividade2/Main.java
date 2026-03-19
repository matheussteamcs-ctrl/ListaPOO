package Atividade2;

public class Main {
    public static void main(String[] args){
        Contato c1 = new Contato();

        c1.setNome("Matheus");
        c1.setNumero("991163861");
        System.out.println("Nome: " + c1.getNome());
        System.out.println("Numero: " + c1.getNumero());

        c1.setNumero("9116386");
        System.out.println("Numero: " + c1.getNumero());
    }
}

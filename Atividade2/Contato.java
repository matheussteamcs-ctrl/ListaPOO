package Atividade2;

public class Contato {
    private String nome;
    private String numero;
     
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNumero() {
        return numero;
    }
    
    public void setNumero(String numero) {
        if(numero.length() >= 8){
            this.numero = numero;
        }else{
            System.out.println("O número deve conter no minimo 8 digitos;");
        }
    }

    
}


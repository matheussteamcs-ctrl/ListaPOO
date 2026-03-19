package Atividade8;

public class Usuario {
    private String login;
    private String senha;
    private int tentativasFalhas;
    private boolean bloqueado;

    public boolean autenticar(String senha){
        if(bloqueado){
            System.out.println("Usuário bloqueado");
            return false;
        }

        if(this.senha.equals(senha)){
            tentativasFalhas = 0;
            return true;
        } else {
            tentativasFalhas++;
            System.out.println("Senha incorreta");

            if(tentativasFalhas >= 3){
                bloqueado = true;
                System.out.println("Usuário bloqueado");
            }
            return false;
        }
    }
}
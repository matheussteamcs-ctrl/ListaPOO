package Atividade6;

public class Musica {
    private String titulo;
    private String artista;
    private int duracao;

    public Musica(String titulo, String artista, int duracao){
        this.titulo = titulo;
        this.artista = artista;
        this.duracao = duracao;
    }

    public String getTitulo(){
        return titulo;
    }

    public String getArtista(){
        return artista;
    }

    public String getDuracaoFormatada(){
        int min = duracao / 60;
        int seg = duracao % 60;

        if(seg < 10){
            return min + ":0" + seg;
        }

        return min + ":" + seg;
    }
}

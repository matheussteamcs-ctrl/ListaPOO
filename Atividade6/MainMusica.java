package Atividade6;

public class MainMusica {
    public static void main(String[] args) {
        Musica m1 = new Musica("Numb", "Linkin Park", 230);

        if(m1 != null){
            System.out.println("Título: " + m1.getTitulo());
            System.out.println("Artista: " + m1.getArtista());
            System.out.println("Duração: " + m1.getDuracaoFormatada());
        }
    }
}

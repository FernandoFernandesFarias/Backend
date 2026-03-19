import java.util.Random;
import java.util.Scanner;

public class Atividades {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Random gerador = new Random();

        // ==========================================================
        // 1. Gerador de Senhas
        // ==========================================================
        System.out.println("--- 1. Gerador de Senhas ---");

        String caracteresPossiveis = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        String senhaGerada = "";

        for (int i = 0; i < 8; i++) {
            int posicaoSorteada = gerador.nextInt(caracteresPossiveis.length());

            senhaGerada = senhaGerada + caracteresPossiveis.charAt(posicaoSorteada);
        }

        System.out.println("Senha gerada: " + senhaGerada);
        System.out.println("------------------------------------------\n");


        // ==========================================================
        // 2. Gerador de Jogador
        // ==========================================================
        System.out.println("--- 2. Gerador de Jogador ---");

        String[] nomes = {"Cássio", "Neymar", "Vini", "Alisson", "Marquinhos"};
        String[] sobrenomes = {"Ramos", "Júnior", "Silva", "Becker", "Costa"};
        String[] posicoes = {"goleiro", "atacante", "zagueiro", "meio-campo", "lateral"};
        String[] times = {"Corinthians", "Paris Saint-Germain", "Real Madrid", "Liverpool", "Flamengo"};

        int indiceNome = gerador.nextInt(nomes.length);
        int indiceSobrenome = gerador.nextInt(sobrenomes.length);
        int indicePosicao = gerador.nextInt(posicoes.length);
        int indiceTime = gerador.nextInt(times.length);

        int idade = gerador.nextInt(20) + 18;

        String jogadorFinal = nomes[indiceNome] + " " + sobrenomes[indiceSobrenome] +
                " é um futebolista brasileiro de " + idade +
                " anos que atua como " + posicoes[indicePosicao] +
                ". Atualmente defende o " + times[indiceTime] + ".";

        System.out.println(jogadorFinal);
        System.out.println("------------------------------------------\n");


        // ==========================================================
        // 3. Gerador de Filmes
        // ==========================================================
        System.out.println("--- 3. Gerador de Filmes ---");

        String[] titulos = {"A Jornada Estelar", "O Mistério da Meia-Noite", "Ataque dos Insetos", "O Último Suspiro", "Aventuras no Espaço"};
        String[] generos = {"Ficção Científica", "Suspense", "Ação", "Drama", "Comédia"};

        System.out.println("Quantos filmes você deseja gerar?");
        int quantidade = entrada.nextInt();
        System.out.println();

        for (int i = 0; i < quantidade; i++) {
            int indiceTitulo = gerador.nextInt(titulos.length);
            int indiceGenero = gerador.nextInt(generos.length);

            int duracao = gerador.nextInt(101) + 80;

            System.out.println("\"" + titulos[indiceTitulo] + "\" é um filme de " +
                    generos[indiceGenero] + " com duração de " + duracao + " minutos.");
        }
        System.out.println("------------------------------------------");

        entrada.close();
    }
}
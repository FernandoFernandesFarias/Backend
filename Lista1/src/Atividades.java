import java.util.Scanner;

public class Atividades {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // --- Exercício 1 ---
        System.out.println("Bem-vindo ao Sistema de Controle de Times!");
        System.out.println("------------------------------------------");

        // --- Exercício 2 ---
        String nome = "João Pereira";
        String cargo = "Desenvolvedor Backend";
        double salario = 5200.00;

        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: R$ " + salario);
        System.out.println("------------------------------------------");

        // --- Exercício 3 ---
        String produto = "Mouse Gamer";
        int codigo = 9876;
        double preco = 159.90;
        boolean emPromocao = false;

        System.out.println("Produto: " + produto);
        System.out.println("Código: " + codigo);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Promoção: " + emPromocao);
        System.out.println("------------------------------------------");

        // --- Exercício 4 ---
        System.out.println("Digite o valor total da compra:");
        double valorCompra = entrada.nextDouble();

        if (valorCompra > 100) {
            double desconto = valorCompra * 0.10;
            double valorFinal = valorCompra - desconto;
            System.out.println("Valor final com desconto: R$ " + valorFinal);
        } else {
            System.out.println("Valor final sem desconto: R$ " + valorCompra);
        }
        System.out.println("------------------------------------------");

        // --- Exercício 5 ---
        System.out.println("Digite a sua idade:");
        int idade = entrada.nextInt();

        if (idade < 12) {
            System.out.println("Categoria: Infantil");
        } else if (idade >= 12 && idade <= 17) {
            System.out.println("Categoria: Adolescente");
        } else {
            System.out.println("Categoria: Adulto");
        }
        System.out.println("------------------------------------------");

        // --- Exercício 6 ---
        int[] notas = {5, 7, 9, 6, 8};
        double soma = 0;

        System.out.print("Notas: ");
        for (int i = 0; i < notas.length; i++) {
            System.out.print(notas[i] + " ");
            soma = soma + notas[i];
        }
        System.out.println();

        double media = soma / 5;
        System.out.println("Média: " + media);
        System.out.println("------------------------------------------");

        // --- Exercício 7 ---
        System.out.println("Digite o peso (kg):");
        double peso = entrada.nextDouble();

        System.out.println("Digite a altura (m):");
        double altura = entrada.nextDouble();

        // Chamando o método que foi criado lá embaixo, fora do main
        double imc = calcularIMC(peso, altura);
        System.out.println("IMC calculado: " + imc);
        System.out.println("------------------------------------------");

        // --- Exercício 8 ---
        // Esse nextLine vazio serve para limpar a quebra de linha que sobrou do nextDouble da altura
        entrada.nextLine();

        System.out.println("Digite o nome completo do cliente:");
        String nomeCompleto = entrada.nextLine();

        String nomeSemEspaco = nomeCompleto.replace(" ", "");
        int numeroCaracteres = nomeSemEspaco.length();
        System.out.println("Número de caracteres: " + numeroCaracteres);

        String nomeMaiusculo = nomeCompleto.toUpperCase();
        System.out.println("Maiúsculas: " + nomeMaiusculo);

        String nomeMinusculo = nomeCompleto.toLowerCase();
        boolean contemSilva = nomeMinusculo.contains("silva");
        System.out.println("Contém \"Silva\": " + contemSilva);

        entrada.close();
    }

    // Método criado para o Exercício 7 (tem que ficar fora do main)
    public static double calcularIMC(double peso, double altura) {
        double resultado = peso / (altura * altura);
        return resultado;
    }
}
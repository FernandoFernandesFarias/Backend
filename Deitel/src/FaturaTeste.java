public class FaturaTeste {
    public static void main(String[] args) {
        Fatura fatura1 = new Fatura("001", "Chip de Celular Corporativo", 45, 29.90);

        Fatura fatura2 = new Fatura("002", "Teclado com defeito", -5, -150.00);

        System.out.println("Fatura 1: " + fatura1.getDescricao() + " | Qtd: " + fatura1.getQuantidade());
        System.out.println("Total: R$ " + fatura1.getTotalFatura());

        System.out.println("\nFatura 2: " + fatura2.getDescricao() + " | Qtd: " + fatura2.getQuantidade() + " (ajustado para zero)");
        System.out.println("Total: R$ " + fatura2.getTotalFatura());
    }
}
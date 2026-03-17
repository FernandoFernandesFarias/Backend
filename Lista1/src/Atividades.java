public class Atividades {

    public void ex1() {
        System.out.println("Bem-vindo ao Sistema de Controle de Times!");
    }

    public void ex2() {
        System.out.println("Nome: João Pereira");
        System.out.println("Cargo: Desenvolvedor Backend");
        System.out.println("Salário: R$ 5200.00");
    }

    public void ex3() {
        String nome = "Mouse Gamer";
        int cod = 9876;
        double preco = 159.00;
        boolean promo = false;

        System.out.println("Produto " + nome);
        System.out.println("Código " + cod);
        System.out.println("Preço:  R$" + preco);
        System.out.println("Promoção " + promo);
    }

    public void ex4() {
        double compra = 500;

        if (compra > 100) {
            System.out.println("Valor final com desconto: R$" + (compra - (compra* 0.10)));
        } else {
            System.out.println("Valor da compra: R$" + compra);
        }
    }

    public static void main(String[] args) {
        Atividades atividade = new Atividades();

        System.out.println("========= Ex 1 =========");
        atividade.ex1();
        System.out.println("========= Ex 2 =========");
        atividade.ex2();
        System.out.println("========= Ex 3 =========");
        atividade.ex3();
        System.out.println("========= Ex 4 =========");
        atividade.ex4();
    }
}
public class EmpregadoTeste {
    public static void main(String[] args) {
        Empregado emp1 = new Empregado("Carlos", "Silva", 3500.00);
        Empregado emp2 = new Empregado("Ana", "Souza", 4200.00);

        System.out.println("Salário anual original:");
        System.out.println(emp1.getNome() + ": R$ " + emp1.getSalarioAnual());
        System.out.println(emp2.getNome() + ": R$ " + emp2.getSalarioAnual());

        emp1.setSalarioMensal(emp1.getSalarioMensal() * 1.10);
        emp2.setSalarioMensal(emp2.getSalarioMensal() * 1.10);

        System.out.println("\nSalário anual após aumento de 10% no salário mensal:");
        System.out.println(emp1.getNome() + ": R$ " + emp1.getSalarioAnual());
        System.out.println(emp2.getNome() + ": R$ " + emp2.getSalarioAnual());
    }
}
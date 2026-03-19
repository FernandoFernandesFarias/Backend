public class DataTeste {
    public static void main(String[] args) {
        System.out.println("Testando datas válidas:");
        Data data1 = new Data(5, 3, 2026);
        data1.displayData();

        Data data2 = new Data(29, 2, 2024);
        data2.displayData();

        System.out.println("\nTestando datas inválidas (conforme exigido pelo enunciado):");
        Data data3 = new Data(29, 2, 2026);
        data3.displayData();

        Data data4 = new Data(15, 15, 2026);
        data4.displayData();
    }
}
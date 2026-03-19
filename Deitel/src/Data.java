import java.time.Year;

public class Data {
    private int mes;
    private int dia;
    private int ano;

    public Data(int dia, int mes, int ano) {
        setAno(ano);
        setMes(mes);
        setDia(dia);
    }

    public int getAno() { return ano; }
    public void setAno(int ano) {
        this.ano = ano;
    }

    public int getMes() { return mes; }
    public void setMes(int mes) {
        if (mes >= 1 && mes <= 12) {
            this.mes = mes;
        } else {
            System.out.println("Aviso: Mês " + mes + " inválido. Ajustando para 1.");
            this.mes = 1;
        }
    }

    public int getDia() { return dia; }
    public void setDia(int dia) {
        boolean diaValido = false;

        if (this.mes == 2) {
            if (Year.isLeap(this.ano)) {
                diaValido = (dia >= 1 && dia <= 29);
            } else {
                diaValido = (dia >= 1 && dia <= 28);
            }
        } else if (this.mes == 4 || this.mes == 6 || this.mes == 9 || this.mes == 11) {
            diaValido = (dia >= 1 && dia <= 30);
        } else {
            diaValido = (dia >= 1 && dia <= 31);
        }

        if (diaValido) {
            this.dia = dia;
        } else {
            System.out.println("Aviso: Dia " + dia + " é inválido para o mês " + this.mes + " de " + this.ano + ". Ajustando para 1.");
            this.dia = 1;
        }
    }

    public void displayData() {
        System.out.println(this.dia + "/" + this.mes + "/" + this.ano);
    }
}
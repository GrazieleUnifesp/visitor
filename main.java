public class Main {
    public static void main(String[] args) {

        Relatorio r1 = new RelatorioA();
        Relatorio r2 = new RelatorioB();

        r1.gerarPDF();
        r1.gerarHTML();

        r2.gerarXML();
        r2.gerarPlanilha();
    }
}
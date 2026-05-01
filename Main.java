public class Main {
    public static void main(String[] args) {

        Relatorio r1 = new RelatorioA();
        Relatorio r2 = new RelatorioB();

        // Ainda usando métodos antigos
        r1.gerarHTML();
        r2.gerarXML();

        // Novo formato via Visitor
        Visitor pdf = new GeradorPDF();

        r1.aceitar(pdf);
        r2.aceitar(pdf);
    }
}
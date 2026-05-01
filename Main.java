public class Main {
    public static void main(String[] args) {

        Relatorio r1 = new RelatorioA();
        Relatorio r2 = new RelatorioB();

        Visitor pdf = new GeradorPDF();
        Visitor html = new GeradorHTML();
        Visitor xml = new GeradorXML();
        Visitor planilha = new GeradorPlanilha();

        r1.aceitar(pdf);
        r1.aceitar(html);
        r1.aceitar(xml);

        r2.aceitar(planilha);
        r2.aceitar(pdf);
    }
}
public class RelatorioB implements Relatorio {

    @Override
    public void gerarPDF() {
        System.out.println("Relatorio B em PDF");
    }

    @Override
    public void gerarHTML() {
        System.out.println("Relatorio B em HTML");
    }

    @Override
    public void gerarXML() {
        System.out.println("Relatorio B em XML");
    }

    @Override
    public void gerarPlanilha() {
        System.out.println("Relatorio B em Planilha");
    }
}
public class RelatorioB implements Relatorio {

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

    @Override
    public void aceitar(Visitor visitor) {
        visitor.visitarRelatorioB(this);
    }
}
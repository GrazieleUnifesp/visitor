public class RelatorioA implements Relatorio {

    @Override
    public void gerarHTML() {
        System.out.println("Relatorio A em HTML");
    }

    @Override
    public void gerarXML() {
        System.out.println("Relatorio A em XML");
    }

    @Override
    public void gerarPlanilha() {
        System.out.println("Relatorio A em Planilha");
    }

    @Override
    public void aceitar(Visitor visitor) {
        visitor.visitarRelatorioA(this);
    }
}
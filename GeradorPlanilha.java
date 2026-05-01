public class GeradorPlanilha implements Visitor {

    @Override
    public void visitarRelatorioA(RelatorioA r) {
        System.out.println("Planilha -> " + r.getDados());
    }

    @Override
    public void visitarRelatorioB(RelatorioB r) {
        System.out.println("Planilha -> " + r.getDados());
    }
}
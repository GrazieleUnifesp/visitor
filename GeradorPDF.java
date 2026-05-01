public class GeradorPDF implements Visitor {

    @Override
    public void visitarRelatorioA(RelatorioA r) {
        System.out.println("PDF -> " + r.getDados());
    }

    @Override
    public void visitarRelatorioB(RelatorioB r) {
        System.out.println("PDF -> " + r.getDados());
    }
}
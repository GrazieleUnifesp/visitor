public class GeradorXML implements Visitor {

    @Override
    public void visitarRelatorioA(RelatorioA r) {
        System.out.println("<xml> " + r.getDados() + " </xml>");
    }

    @Override
    public void visitarRelatorioB(RelatorioB r) {
        System.out.println("<xml> " + r.getDados() + " </xml>");
    }
}
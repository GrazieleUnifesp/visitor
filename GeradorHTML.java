public class GeradorHTML implements Visitor {

    @Override
    public void visitarRelatorioA(RelatorioA r) {
        System.out.println("<html> " + r.getDados() + " </html>");
    }

    @Override
    public void visitarRelatorioB(RelatorioB r) {
        System.out.println("<html> " + r.getDados() + " </html>");
    }
}
public class GeradorPDF implements Visitor {

    @Override
    public void visitarRelatorioA(RelatorioA r) {
        System.out.println("Gerando PDF do Relatorio A");
    }

    @Override
    public void visitarRelatorioB(RelatorioB r) {
        System.out.println("Gerando PDF do Relatorio B");
    }
}
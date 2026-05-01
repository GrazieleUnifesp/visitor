public class RelatorioB implements Relatorio {

    private String dados = "Dados do Relatorio B";

    public String getDados() {
        return dados;
    }

    @Override
    public void aceitar(Visitor visitor) {
        visitor.visitarRelatorioB(this);
    }
}
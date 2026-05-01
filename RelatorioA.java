public class RelatorioA implements Relatorio {

    private String dados = "Dados do Relatorio A";

    public String getDados() {
        return dados;
    }

    @Override
    public void aceitar(Visitor visitor) {
        visitor.visitarRelatorioA(this);
    }
}
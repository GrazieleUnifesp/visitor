public interface Relatorio {
    void gerarHTML();
    void gerarXML();
    void gerarPlanilha();

    // Novo método do Visitor
    void aceitar(Visitor visitor);
}
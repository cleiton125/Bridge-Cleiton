package bridge.concrete;

import bridge.abstraction.Documento;
import bridge.implementation.GeradorArquivo;

public class ContratoSimplificado extends Documento {
    private String parteA;
    private String parteB;
    private String clausulas;

    public ContratoSimplificado(GeradorArquivo gerador, String parteA, String parteB, String clausulas) {
        super(gerador);
        this.parteA = parteA;
        this.parteB = parteB;
        this.clausulas = clausulas;
    }

    @Override
    public void gerar() {
        String conteudo = "Contrato Simplificado\nPartes: " + parteA + " e " + parteB + "\nClausulas: " + clausulas;
        gerador.escrever(conteudo);
    }
}

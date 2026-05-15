package bridge.concrete;

import bridge.abstraction.Documento;
import bridge.implementation.GeradorArquivo;

public class RelatorioGerencial extends Documento {
    private String indicadores;
    private String resultados;

    public RelatorioGerencial(GeradorArquivo gerador, String indicadores, String resultados) {
        super(gerador);
        this.indicadores = indicadores;
        this.resultados = resultados;
    }

    @Override
    public void gerar() {
        String conteudo = "Relatorio Gerencial\nIndicadores: " + indicadores + "\nResultados: " + resultados;
        gerador.escrever(conteudo);
    }
}

package bridge.concrete;

import bridge.abstraction.Documento;
import bridge.implementation.GeradorArquivo;

public class PropostaComercial extends Documento {
    private String servico;
    private double valor;

    public PropostaComercial(GeradorArquivo gerador, String servico, double valor) {
        super(gerador);
        this.servico = servico;
        this.valor = valor;
    }

    @Override
    public void gerar() {
        String conteudo = "Proposta Comercial\nServico: " + servico + "\nValor: R$ " + valor;
        gerador.escrever(conteudo);
    }
}

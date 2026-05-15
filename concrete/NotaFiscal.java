package bridge.concrete;

import bridge.abstraction.Documento;
import bridge.implementation.GeradorArquivo;
import java.util.List;

public class NotaFiscal extends Documento {
    private String cliente;
    private List<String> itens;
    private double valorTotal;

    public NotaFiscal(GeradorArquivo gerador, String cliente, List<String> itens, double valorTotal) {
        super(gerador);
        this.cliente = cliente;
        this.itens = itens;
        this.valorTotal = valorTotal;
    }

    @Override
    public void gerar() {
        StringBuilder conteudo = new StringBuilder();
        conteudo.append("Nota Fiscal\nCliente: ").append(cliente).append("\nItens:\n");
        for (String item : itens) {
            conteudo.append("- ").append(item).append("\n");
        }
        conteudo.append("Total: R$ ").append(valorTotal);
        gerador.escrever(conteudo.toString());
    }
}

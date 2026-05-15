package bridge;

import bridge.abstraction.Documento;
import bridge.concrete.*;
import bridge.factory.GeradorFactory;
import bridge.implementation.GeradorArquivo;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TESTE DAS COMBINACOES OBRIGATORIAS ===\n");

        // 1. Relatório Gerencial em PDF
        Documento relatorio = new RelatorioGerencial(GeradorFactory.getGerador("PDF"), "Vendas +20%", "Lucro R$ 50k");
        relatorio.gerar();

        // 2. Proposta Comercial em HTML
        Documento proposta = new PropostaComercial(GeradorFactory.getGerador("HTML"), "Desenvolvimento de Software", 15000.0);
        proposta.gerar();

        // 3. Nota Fiscal em JSON (Com múltiplos itens bônus)
        Documento notaFiscal = new NotaFiscal(GeradorFactory.getGerador("JSON"), "Empresa X", Arrays.asList("Teclado", "Mouse", "Monitor"), 1200.50);
        notaFiscal.gerar();

        // 4. Contrato em TXT
        Documento contrato = new ContratoSimplificado(GeradorFactory.getGerador("TXT"), "Cleiton", "Contratante", "Pagamento em 30 dias");
        contrato.gerar();

        System.out.println("\n=== BÔNUS: SISTEMA INTERATIVO ===");
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Escolha o formato para exportar um novo Relatorio (TXT, HTML, PDF, JSON, XML): ");
        String formato = scanner.nextLine();
        
        try {
            GeradorArquivo geradorDinamico = GeradorFactory.getGerador(formato);
            Documento relatorioDinamico = new RelatorioGerencial(geradorDinamico, "Crescimento Q3", "Meta atingida");
            relatorioDinamico.gerar();
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        scanner.close();
    }
}

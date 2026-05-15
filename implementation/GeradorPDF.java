package bridge.implementation;

public class GeradorPDF implements GeradorArquivo {
    @Override
    public void escrever(String conteudo) {
        System.out.println("=== GERANDO PDF... ===");
        System.out.println("[PDF FORMATADO]");
        System.out.println(conteudo);
        System.out.println("[FIM DO PDF]");
        System.out.println("======================\n");
    }
}

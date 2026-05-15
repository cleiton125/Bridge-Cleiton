package bridge.implementation;

public class GeradorHTML implements GeradorArquivo {
    @Override
    public void escrever(String conteudo) {
        System.out.println("=== ARQUIVO.HTML ===");
        System.out.println("<html><body>");
        System.out.println("<p>" + conteudo.replace("\n", "<br>") + "</p>");
        System.out.println("</body></html>");
        System.out.println("====================\n");
    }
}

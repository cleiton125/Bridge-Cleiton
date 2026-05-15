package bridge.implementation;

public class GeradorXML implements GeradorArquivo {
    @Override
    public void escrever(String conteudo) {
        System.out.println("=== ARQUIVO.XML ===");
        System.out.println("<documento>");
        System.out.println("  <conteudo>" + conteudo.replace("\n", " ") + "</conteudo>");
        System.out.println("</documento>");
        System.out.println("===================\n");
    }
}

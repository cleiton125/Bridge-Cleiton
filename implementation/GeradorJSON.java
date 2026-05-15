package bridge.implementation;

public class GeradorJSON implements GeradorArquivo {
    @Override
    public void escrever(String conteudo) {
        System.out.println("=== ARQUIVO.JSON ===");
        System.out.println("{");
        System.out.println("  \"documento\": \"" + conteudo.replace("\n", " | ") + "\"");
        System.out.println("}");
        System.out.println("====================\n");
    }
}

package bridge.implementation;

public class GeradorTXT implements GeradorArquivo {
    @Override
    public void escrever(String conteudo) {
        System.out.println("=== ARQUIVO.TXT ===");
        System.out.println(conteudo);
        System.out.println("===================\n");
    }
}

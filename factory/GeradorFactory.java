package bridge.factory;

import bridge.implementation.*;

public class GeradorFactory {
    public static GeradorArquivo getGerador(String tipo) {
        switch (tipo.toUpperCase()) {
            case "TXT": return new GeradorTXT();
            case "HTML": return new GeradorHTML();
            case "PDF": return new GeradorPDF();
            case "JSON": return new GeradorJSON();
            case "XML": return new GeradorXML();
            default: throw new IllegalArgumentException("Formato invalido.");
        }
    }
}

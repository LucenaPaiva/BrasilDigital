package util;

public class GeradorNumeroConta {
    private static int contador = 100;

    public static int gerar() {
        contador++;
        return contador;
    }
}

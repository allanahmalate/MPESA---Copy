//Allen - metodo para gerar codico
import java.util.Random;

public class Gerador {
    private char [] tudo = {'A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z','1','2','3','4','5','6','7','8','9','0'};
    private Random r;

    public Gerador() {
        r = new Random();
    }

    // Método para gerar um único caractere (Letra ou Número)
    public char gerarChar()
    {
        int x, i= tudo.length;
        x = r.nextInt(i+1);
        return tudo[x];
    }

    // Método para gerar uma String aleatória
    public String gerarCodigo()
    {
        String cod = "";
        final int TAMANHO = 8;
        for (int i = 0; i < TAMANHO; i++) {
            cod += gerarChar();
        }
        return cod;
    }
}
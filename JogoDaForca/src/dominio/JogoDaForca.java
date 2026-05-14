package dominio;

import java.util.ArrayList;
import java.util.Random;
import servicos.TextFileApps;

public class JogoDaForca {
    private String palavra;
    private String[] palavrasDoJogo;
    private int numTentativas;
    private boolean venceu;
    
    public JogoDaForca() {
        TextFileApps textFileApps = new TextFileApps();
        this.palavrasDoJogo = textFileApps.readTextFile("palavras.txt");
        iniciarNovoJogo();
    }

    public void iniciarNovoJogo() {
        this.numTentativas = 15;
        this.venceu = false;
        sorteiaPalavraJogo();
    }

    public void sorteiaPalavraJogo() {
        if (palavrasDoJogo != null && palavrasDoJogo.length > 0) {
            Random random = new Random();
            int indice = random.nextInt(palavrasDoJogo.length);
            this.palavra = palavrasDoJogo[indice].toUpperCase();
        } else {
            this.palavra = "JAVA";
        }
    }

    public ArrayList<Integer> verificaLetra(char letra) {
        ArrayList<Integer> posicoes = new ArrayList<>();
        
        if (numTentativas > 0) {
            numTentativas--; 
        }

        for (int i = 0; i < palavra.length(); i++) {
            if (palavra.charAt(i) == Character.toUpperCase(letra)) {
                posicoes.add(i);
            }
        }
        
        return posicoes;
    }

    public boolean verificaFimDeJogo(int letrasDescobertas) {
        if (letrasDescobertas == palavra.length()) {
            venceu = true;
            return true;
        }
        if (numTentativas <= 0) {
            venceu = false;
            return true;
        }
        return false;
    }

    public int getNumTentativas() {
        return numTentativas;
    }

    public String getPalavra() {
        return palavra;
    }

    public boolean isVenceu() {
        return venceu;
    }
}
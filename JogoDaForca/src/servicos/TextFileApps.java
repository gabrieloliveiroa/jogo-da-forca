package servicos;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class TextFileApps {

    public String[] readTextFile(String arquivo) {
        List<String> listaPalavras = new ArrayList<>();
        
        try {
            Path path = Paths.get(arquivo);
            List<String> linhas = Files.readAllLines(path);
            
            for (String linha : linhas) {
                String[] palavrasNaLinha = linha.split("\\s+"); 
                for (String p : palavrasNaLinha) {
                    if (!p.trim().isEmpty()) {
                        listaPalavras.add(p.trim());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
            return new String[0]; 
        }

        return listaPalavras.toArray(new String[0]);
    }
}
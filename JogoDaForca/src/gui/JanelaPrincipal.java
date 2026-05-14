package gui;

import dominio.JogoDaForca;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;

public class JanelaPrincipal extends JFrame {
    
    private JogoDaForca jogo;
    private JLabel lblPalavraOculta;
    private JLabel lblTentativas;
    private JPanel painelTeclado;
    private char[] estadoPalavra;
    private int letrasDescobertasCount;
    private ArrayList<JButton> botoesLetras;

    public JanelaPrincipal() {
        super("Jogo da Forca");
        jogo = new JogoDaForca();
        configurarJanela();
        iniciarInterface();
    }

    private void configurarJanela() {
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    private void iniciarInterface() {
        JPanel painelSuperior = new JPanel();
        painelSuperior.setBorder(BorderFactory.createTitledBorder("Adivinhe a palavra"));
        lblPalavraOculta = new JLabel("", SwingConstants.CENTER);
        lblPalavraOculta.setFont(new Font("Monospaced", Font.BOLD, 40));
        painelSuperior.add(lblPalavraOculta);
        add(painelSuperior, BorderLayout.NORTH);

        painelTeclado = new JPanel(new GridLayout(3, 10, 5, 5));
        painelTeclado.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        String[] letras = {
            "Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P",
            "A", "S", "D", "F", "G", "H", "J", "K", "L", "Ç",
            "Z", "X", "C", "V", "B", "N", "M" 
        };

        botoesLetras = new ArrayList<>();
        ActionListener letraAction = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JButton btn = (JButton) e.getSource();
                processarPalpite(btn.getText().charAt(0), btn);
            }
        };

        for (String l : letras) {
            JButton btn = new JButton(l);
            btn.setFont(new Font("Arial", Font.BOLD, 14));
            btn.addActionListener(letraAction);
            botoesLetras.add(btn);
            painelTeclado.add(btn);
        }
        
        
        add(painelTeclado, BorderLayout.CENTER);

        JPanel painelInferior = new JPanel(new BorderLayout());
        
        JPanel painelBotoes = new JPanel(new FlowLayout());
        JButton btnNovo = new JButton("Novo jogo");
        JButton btnConferir = new JButton("Conferir");
        JButton btnSair = new JButton("Sair");

        btnNovo.addActionListener(e -> reiniciarJogo());
        btnSair.addActionListener(e -> System.exit(0));
        
        btnConferir.setEnabled(false); 

        painelBotoes.add(btnNovo);
        painelBotoes.add(btnConferir);
        painelBotoes.add(btnSair);

        lblTentativas = new JLabel("Você tem 15 tentativas");
        lblTentativas.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 0));
        lblTentativas.setFont(new Font("Arial", Font.PLAIN, 14));

        painelInferior.add(painelBotoes, BorderLayout.CENTER);
        painelInferior.add(lblTentativas, BorderLayout.SOUTH);
        
        add(painelInferior, BorderLayout.SOUTH);

        atualizarVisualInicial();
    }

    private void atualizarVisualInicial() {
        String palavraSorteada = jogo.getPalavra();
        estadoPalavra = new char[palavraSorteada.length()];
        letrasDescobertasCount = 0;
        
        for (int i = 0; i < estadoPalavra.length; i++) {
            estadoPalavra[i] = '_';
        }
        atualizarLabelPalavra();
        lblTentativas.setText("Você tem " + jogo.getNumTentativas() + " tentativas");
        
        for(JButton btn : botoesLetras) {
            btn.setEnabled(true);
        }
    }

    private void atualizarLabelPalavra() {
        StringBuilder sb = new StringBuilder();
        for (char c : estadoPalavra) {
            sb.append(c).append(" ");
        }
        lblPalavraOculta.setText(sb.toString());
    }

    private void processarPalpite(char letra, JButton btnOrigem) {
        
        btnOrigem.setEnabled(false);

        ArrayList<Integer> indices = jogo.verificaLetra(letra);

        if (!indices.isEmpty()) {
            for (int index : indices) {
                estadoPalavra[index] = jogo.getPalavra().charAt(index);
                letrasDescobertasCount++;
            }
            atualizarLabelPalavra();
        }

        lblTentativas.setText("Você tem " + jogo.getNumTentativas() + " tentativas");

        if (jogo.verificaFimDeJogo(letrasDescobertasCount)) {
            travarBotoes();
            if (jogo.isVenceu()) {
                JOptionPane.showMessageDialog(this, "Parabéns! Você venceu! A palavra era: " + jogo.getPalavra());
            } else {
                JOptionPane.showMessageDialog(this, "Game Over! Suas tentativas acabaram.\nA palavra era: " + jogo.getPalavra());
            }
        }
    }

    private void reiniciarJogo() {
        jogo.iniciarNovoJogo();
        atualizarVisualInicial();
    }

    private void travarBotoes() {
        for (JButton btn : botoesLetras) {
            btn.setEnabled(false);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new JanelaPrincipal().setVisible(true);
        });
    }
}
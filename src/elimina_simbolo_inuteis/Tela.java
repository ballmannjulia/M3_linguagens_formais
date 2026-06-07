package elimina_simbolo_inuteis;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class Tela extends JFrame {
    private JTextArea campoEntrada;
    private JTextArea campoSaida;
    private JButton analisarButton;
    private JButton limparButton;
    private JButton exemploButton;

    public Tela() {
        criarTela();
    }

    private void criarTela() {
        setTitle("Eliminacao de Simbolos Inuteis em GLC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        campoEntrada = new JTextArea(12, 60);
        campoEntrada.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        campoEntrada.setLineWrap(false);
        campoEntrada.setText(exemploPadrao());
        JScrollPane scrollEntrada = new JScrollPane(campoEntrada);
        scrollEntrada.setBorder(BorderFactory.createTitledBorder("Entrada da Gramatica"));

        campoSaida = new JTextArea(20, 60);
        campoSaida.setEditable(false);
        campoSaida.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        campoSaida.setLineWrap(false);
        JScrollPane scrollSaida = new JScrollPane(campoSaida);
        scrollSaida.setBorder(BorderFactory.createTitledBorder("Saida com passo a passo"));

        JPanel camposPanel = new JPanel();
        camposPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
        camposPanel.setLayout(new BoxLayout(camposPanel, BoxLayout.Y_AXIS));
        camposPanel.add(scrollEntrada);
        camposPanel.add(Box.createVerticalStrut(8));
        camposPanel.add(scrollSaida);

        JPanel botoesPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        exemploButton = new JButton("Carregar Exemplo");
        limparButton = new JButton("Limpar");
        analisarButton = new JButton("Analisar");
        botoesPanel.add(exemploButton);
        botoesPanel.add(limparButton);
        botoesPanel.add(analisarButton);

        add(camposPanel, BorderLayout.CENTER);
        add(botoesPanel, BorderLayout.SOUTH);

        exemploButton.addActionListener(e -> campoEntrada.setText(exemploPadrao()));
        limparButton.addActionListener(e -> limparCampos());
        analisarButton.addActionListener(e -> analisarEntrada());
    }

    private void analisarEntrada() {
        try {
            Gramatica gramatica = Gramatica.parse(campoEntrada.getText());
            campoSaida.setText(gramatica.analisar());
            campoSaida.setCaretPosition(0);
        } catch (IllegalArgumentException ex) {
            campoSaida.setText("");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro na entrada", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        campoEntrada.setText("");
        campoSaida.setText("");
        campoEntrada.requestFocus();
    }

    private static String exemploPadrao() {
        return "Simbolo inicial = S\n"
                + "Producoes\n"
                + "S -> A B | C\n"
                + "A -> a A | a\n"
                + "B -> b\n"
                + "C -> c D\n"
                + "D -> d D\n"
                + "E -> e\n";
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("--console")) {
            try {
                String entrada = new String(System.in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8).trim();
                if (entrada.isEmpty()) {
                    entrada = exemploPadrao();
                }
                Gramatica gramatica = Gramatica.parse(entrada);
                System.out.println(gramatica.analisar());
            } catch (Exception ex) {
                System.err.println("Erro: " + ex.getMessage());
            }
            return;
        }

        SwingUtilities.invokeLater(() -> new Tela().setVisible(true));
    }
}

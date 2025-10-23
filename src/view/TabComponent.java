package view;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

/**
 * Painel customizado para ser usado como o cabeçalho de uma aba em um JTabbedPane.
 * Contém um título (JLabel) e um botão de fechar (JButton).
 */
public class TabComponent extends JPanel {

    private final JTabbedPane pane;

    public TabComponent(final JTabbedPane pane) {
        // Garante que o painel pai (JTabbedPane) seja recebido
        if (pane == null) {
            throw new NullPointerException("JTabbedPane é nulo");
        }
        this.pane = pane;

        // Define o layout do nosso painel customizado (título à esquerda, botão à direita)
        setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
        setOpaque(false); // Deixa o painel transparente para pegar a cor da aba

        // 1. Cria o JLabel para mostrar o título
        // O título será pego do próprio JTabbedPane depois
        JLabel label = new JLabel() {
            @Override
            public String getText() {
                int i = pane.indexOfTabComponent(TabComponent.this);
                if (i != -1) {
                    return pane.getTitleAt(i);
                }
                return null;
            }
        };
        add(label);
        label.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 5)); // Espaçamento entre o título e o botão

        // 2. Cria o botão de fechar
        JButton button = new JButton("x");
        button.setMargin(new java.awt.Insets(0, 2, 0, 2)); // Deixa o botão pequeno
        button.setFocusable(false); // Tira a marca de foco ao redor do botão
        
        // 3. Adiciona a ação de fechar ao botão
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int i = pane.indexOfTabComponent(TabComponent.this);
                if (i != -1) {
                    pane.remove(i); // Remove a aba do JTabbedPane
                }
            }
        });
        add(button);
    }
}

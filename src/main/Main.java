
package main;

import view.TelaPrincipal;


public class Main {
    public static void main(String[] args) {
        // Cria uma nova instância da sua tela
        TelaPrincipal tela = new TelaPrincipal();
        
        // Torna a tela visível
        tela.setVisible(true);
        
        // (Opcional, mas recomendado) Centraliza a tela
        tela.setLocationRelativeTo(null); 
    }
}

package aulas.lambda;

import aulas.classe.especial.interna.JanelaChat;

public class JanelaChatE extends JanelaChat {

    public JanelaChatE() {
        jButtonApagar.addActionListener( (ae) -> {
            System.out.println("Apagar");
            
            jTextAreaMensagem.setText("");
            jTextAreaMensagem.requestFocusInWindow();
        });
        
        jButtonEnviar.addActionListener( (ae) -> System.out.println("Enviar"));
    }
    
    public static void main(String[] args) {
        JanelaChatE janela = new JanelaChatE();
    }
}

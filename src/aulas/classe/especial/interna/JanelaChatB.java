package aulas.classe.especial.interna;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaChatB extends JanelaChat {

    public JanelaChatB() {
        super();
        
        jButtonApagar.addActionListener(new ApagarMensagem()); // objeto/instancia de uma classe interna 
        jButtonEnviar.addActionListener(new EnviarMensagem());
    }

    // classe interna
    private class ApagarMensagem implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent ae) {
            jTextAreaMensagem.setText("");
            jTextAreaMensagem.requestFocusInWindow();
        }
    }

    private class EnviarMensagem implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent ae) {
            String msg = jTextAreaMensagem.getText();
            if (msg.isEmpty() == false) {
                jTextAreaHistorico.append(msg + "\n");
                jTextAreaMensagem.setText("");
            }

            jTextAreaMensagem.requestFocusInWindow();
        }
    }

}

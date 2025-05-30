package aulas.classe.especial.interna;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaChatC extends JanelaChat implements ActionListener {

    public JanelaChatC() {
        super();

        jButtonApagar.addActionListener(this);
        jButtonEnviar.addActionListener(this);
    }

    private void enviar() {
        String msg = jTextAreaMensagem.getText();
        if (msg.isEmpty() == false) {
            jTextAreaHistorico.append(msg + "\n");
            jTextAreaMensagem.setText("");
        }

        jTextAreaMensagem.requestFocusInWindow();
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getActionCommand().equals("Apagar")) {
            jTextAreaMensagem.setText("");
            jTextAreaMensagem.requestFocusInWindow();
        } else {
            if (ae.getActionCommand().equals("Enviar")) {
                enviar();
            }
        }
    }

}

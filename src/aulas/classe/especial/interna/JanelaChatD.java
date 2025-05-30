package aulas.classe.especial.interna;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaChatD extends JanelaChat {

    public JanelaChatD() {
//        super(); // esta implicito

        jButtonApagar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                jTextAreaMensagem.setText("");
                jTextAreaMensagem.requestFocusInWindow();
            }
        });

        jButtonEnviar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                String msg = jTextAreaMensagem.getText();
                if (msg.isEmpty() == false) {
                    jTextAreaHistorico.append(msg + "\n");
                    jTextAreaMensagem.setText("");
                }

                jTextAreaMensagem.requestFocusInWindow();
            }
        });
    }

}

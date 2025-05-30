package aulas.classe.especial.interna;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; // é uma interface funcional ou seja dispoe somente um metodo, sendo este actionPerformed
import javax.swing.JTextArea;

public class EnviarMensagem implements ActionListener{
    
    private JTextArea jTextAreaHistorico;
    private JTextArea jTextAreaMensagem;

    public EnviarMensagem(JTextArea jTextAreaHistorico, JTextArea jTextAreaMensagem) {
        this.jTextAreaHistorico = jTextAreaHistorico;
        this.jTextAreaMensagem = jTextAreaMensagem;
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        String msg = jTextAreaMensagem.getText();
        if (msg.isEmpty() == false){
            jTextAreaHistorico.append(msg + "\n");
            jTextAreaMensagem.setText("");
        }
        
        jTextAreaMensagem.requestFocusInWindow();
    }
    
}

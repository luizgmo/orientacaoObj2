package aulas.classe.especial.interna;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; // é uma interface funcional ou seja dispoe somente um metodo, sendo este actionPerformed
import javax.swing.JTextArea;

public class ApagarMensagem implements ActionListener{
    
    private JTextArea jTextAreaMensagem;

    public ApagarMensagem(JTextArea jTextAreaMensagem) {
        this.jTextAreaMensagem = jTextAreaMensagem;
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        jTextAreaMensagem.setText("");
        jTextAreaMensagem.requestFocusInWindow();
    }
    
}

package exercicios.desafio;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) throws Exception {
        String ip = "192.168.1.10";
        int porta = 12345;
        InetAddress endereco = InetAddress.getByName(ip);
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite seu nome de usuário: ");
        String nomeUsuario = scanner.nextLine();
        
        Socket conexao = new Socket(endereco, porta);
        System.out.println("Conexão realizada com sucesso: " + conexao);
        
        ObjectOutputStream output = new ObjectOutputStream(conexao.getOutputStream());
        ObjectInputStream input = new ObjectInputStream(conexao.getInputStream());
        output.flush();
        
        output.writeObject(nomeUsuario);
        output.flush();
        System.out.println("Nome de usuário enviado: " + nomeUsuario);
        
        Thread threadRecepcao = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    String mensagemRecebida;
                    while (true) {
                        mensagemRecebida = (String) input.readObject();
                        System.out.println(mensagemRecebida);
                    }
                } catch (Exception e) {
                    System.out.println("Desconectado do servidor.");
                }
            }
        });
        threadRecepcao.start();
        
        String mensagem;
        
        System.out.println("Digite suas mensagens ou 'sair' para encerrar:");
        while (true) {
            mensagem = scanner.nextLine();
            output.writeObject(mensagem);
            output.flush();
            
            if (mensagem.equalsIgnoreCase("sair")) {
                break;
            }
        }
        
        scanner.close();
        input.close();
        output.close();
        conexao.close();
    }
}

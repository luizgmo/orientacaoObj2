package exercicios.desafio;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Servidor {
    private static final int PORTA = 12345;
    private static List<ClienteHandler> clientes = new ArrayList<>();
    
    public static void main(String[] args) throws Exception {
        String ip = "192.168.1.10";
        InetAddress endereco = InetAddress.getByName(ip);
        
        ServerSocket servidor = new ServerSocket(PORTA, 10, endereco);
        System.out.println("Servidor Inicializado: " + servidor);
        
        while (true) {
            System.out.println("Esperando Conexão");
            Socket conexao = servidor.accept();
            System.out.println("Conexão Realizada com Sucesso: " + conexao);
            
            ClienteHandler clienteHandler = new ClienteHandler(conexao);
            clientes.add(clienteHandler);
            
            Thread thread = new Thread(clienteHandler);
            thread.start();
        }
    }
    
    public static void enviarParaTodos(String mensagem, ClienteHandler remetente) {
        for (ClienteHandler cliente : clientes) {
            if (cliente != remetente) {
                cliente.enviarMensagem(mensagem);
            }
        }
    }
    
    public static void removerCliente(ClienteHandler cliente) {
        clientes.remove(cliente);
    }
    
    static class ClienteHandler implements Runnable {
        private Socket conexao;
        private ObjectOutputStream output;
        private ObjectInputStream input;
        private String nomeUsuario;
        
        public ClienteHandler(Socket conexao) {
            this.conexao = conexao;
            try {
                this.output = new ObjectOutputStream(conexao.getOutputStream());
                this.input = new ObjectInputStream(conexao.getInputStream());
                output.flush();
                
                this.nomeUsuario = (String) input.readObject();
                System.out.println("Usuário conectado: " + nomeUsuario);
                
                enviarMensagem("Bem-vindo à sala de chat, " + nomeUsuario + "!");
                
                enviarParaTodos(nomeUsuario + " entrou na sala!", this);
                
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Erro ao inicializar cliente: " + e.getMessage());
                e.printStackTrace();
            }
        }
        
        @Override
        public void run() {
            try {
                String mensagem;
                
                while (true) {
                    mensagem = (String) input.readObject();
                    System.out.println("Mensagem recebida de " + nomeUsuario + ": " + mensagem);
                    
                    if (mensagem.equalsIgnoreCase("sair")) {
                        break;
                    }
                    
                    enviarParaTodos(nomeUsuario + ": " + mensagem, this);
                }
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Erro na comunicação com cliente: " + e.getMessage());
            } finally {
                try {
                    System.out.println("Cliente " + nomeUsuario + " desconectou.");
                    enviarParaTodos(nomeUsuario + " saiu da sala!", this);
                    input.close();
                    output.close();
                    conexao.close();
                    removerCliente(this);
                } catch (IOException e) {
                    System.out.println("Erro ao fechar conexão: " + e.getMessage());
                }
            }
        }
        
        public void enviarMensagem(String mensagem) {
            try {
                output.writeObject(mensagem);
                output.flush();
            } catch (IOException e) {
                System.out.println("Erro ao enviar mensagem: " + e.getMessage());
            }
        }
    }
}

package com.marcus;
 
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
 
public class SimpleMultiClientServer {
 
    public static void main(String[] args) {
        int port = 9090;
 
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Servidor iniciado. Escutando na porta " + port + "...");
 
            // Loop infinito para aceitar múltiplas conexões
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Novo cliente conectado: " + clientSocket.getInetAddress());
 
                // Delega o processamento do cliente para uma nova Thread
                new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Erro fatal no servidor: " + e.getMessage());
        }
    }
 
    private static void handleClient(Socket socket) {
        // O try-with-resources garante que o socket e os streams sejam fechados automaticamente
        // no fim do bloco, garantindo que a conexão seja não persistente.
        try (
            Socket s = socket; 
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true)
        ) {
            // Lê uma única linha de texto enviada pelo cliente
            String request = in.readLine();
            
            if (request != null) {
                System.out.println("Recebido: " + request);
                // Processa e devolve a resposta ao cliente
                out.println("Servidor: Recebi sua mensagem '" + request + "'. Encerrando conexão.");
            }
 
        } catch (IOException e) {
            System.err.println("Erro ao comunicar com o cliente: " + e.getMessage());
        }
        System.out.println("Conexão com o cliente encerrada pela Thread.");
    }
}
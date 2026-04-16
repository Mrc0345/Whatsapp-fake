package com.marcus;
 
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
 
public class Servidor {
    public static void main(String[] args) throws IOException {
        ServerSocket servidor = new ServerSocket(9090);
 
        System.out.println("Aguardando conexão...");
 
        Socket cliente = servidor.accept(); // bloqueia até um cliente conectar
        System.out.println("Cliente conectado: " + cliente.getInetAddress());
 
        BufferedReader entrada = new BufferedReader(
            new InputStreamReader(cliente.getInputStream())
        );
 
        PrintWriter saida = new PrintWriter(
            cliente.getOutputStream(), 
            true
        );
 
        String mensagem;
 
        while ((mensagem = entrada.readLine()) != null) {
            System.out.println("Recebido: " + mensagem);
            saida.println("Eco: " + mensagem); // responde ao cliente
        }
 
        cliente.close();
        servidor.close();
    }
}
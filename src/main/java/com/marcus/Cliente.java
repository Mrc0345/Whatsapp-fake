package com.marcus;
 
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
 
public class Cliente {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 3003);
 
        PrintWriter saida = new PrintWriter(socket.getOutputStream(), true);
 
        BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
 
        BufferedReader teclado = new BufferedReader(
                new InputStreamReader(System.in));
 
        String linha;
        while ((linha = teclado.readLine()) != null) {
            saida.println(linha); // envia ao servidor
            System.out.println(entrada.readLine()); // lê a resposta
        }
 
        socket.close();
    }
}
 

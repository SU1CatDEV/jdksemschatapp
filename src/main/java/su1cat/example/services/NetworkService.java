package su1cat.example.services;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class NetworkService {

    private Integer index = 0;
    private final HashMap<Integer, Socket> sockets = new HashMap<>();
    private final HashMap<Integer, BufferedReader> readers = new HashMap<>();
    private ServerSocket serverSocket;
    private boolean running = false;

    public void startServerTcp(int port) throws IOException {
        serverSocket = new ServerSocket(port);
        Socket clientSocket = serverSocket.accept();

        sockets.put(index++, clientSocket);

        running = true;
    }

    public int registerClient() throws IOException {
        Socket clientSocket = serverSocket.accept();

        sockets.put(index, clientSocket);
        BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        readers.put(index, in);

        return index++;
    }

    public void pushMessageTcp(String message) throws IOException {
        for(Map.Entry<Integer, Socket> entry : sockets.entrySet()) {
            Socket clientSocket = entry.getValue();

            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
            out.println(message);
        }
    }
}

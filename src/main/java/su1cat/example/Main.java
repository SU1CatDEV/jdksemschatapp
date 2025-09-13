package su1cat.example;

import su1cat.example.client.ClientGUI;
import su1cat.example.server.ServerWindow;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        ServerWindow serverWindow = new ServerWindow();
        new ClientGUI(serverWindow);
        new ClientGUI(serverWindow);
    }
}

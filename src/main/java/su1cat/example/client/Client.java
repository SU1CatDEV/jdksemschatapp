package su1cat.example.client;

import su1cat.example.server.Server;

public class Client {
    private Server server;
    private boolean connected;
    private String name;
    private ClientView view;

    public Client(ClientView view, Server server) {
        this.view = view;
        this.server = server;
    }

    public boolean connectToServer(String name) {
        this.name = name;
        if (server.connectUser(this)){
            printText("Successful connection!\n");
            connected = true;
            String log = server.getLog();
            if (log != null){
                printText(log);
            }
            sendLogEvent("[" + name + " connected]");
            return true;
        } else {
            printText("Could not connect!");
            return false;
        }
    }

    public void disconnectFromServer() {
        if (connected) {
            sendLogEvent("[" + name + " disconnected]");
            connected = false;
            view.disconnectFromServer();
            server.disconnectUser(this);
            printText("You were disconnected!");
        }
    }

    public void sendMessage(String message) {
        if (connected) {
            if (!message.isEmpty()) {
                server.message(name + ": " + message);
            }
        } else {
            printText("No connection to server");
        }
    }

    private void sendLogEvent(String event) {
        if (connected) {
            if (!event.isEmpty()) {
                server.message(event);
            }
        }
    }

    public void serverAnswer(String answer) {
        printText(answer);
    }

    private void printText(String text) {
        view.sendMessage(text);
    }

}

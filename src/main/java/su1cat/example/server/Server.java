package su1cat.example.server;

import su1cat.example.client.Client;
import su1cat.example.repository.LogRepository;

import java.util.ArrayList;
import java.util.List;

public class Server {
    private final List<Client> clientList;
    private static final String LOG_PATH = "src/log.txt";
    private boolean work;

    private final LogRepository logRepository;

    private final ServerView view;

    public Server(ServerView view) {
        clientList = new ArrayList<>();
        logRepository = new LogRepository();
        this.view = view;
    }

    public void startServer() {
        if (work){
            appendLog("Server already started");
        } else {
            work = true;
            appendLog("Server started!");
        }
    }

    public void stopServer() {
        if (!work){
            appendLog("Server already has been stopped");
        } else {
            work = false;
            while (!clientList.isEmpty()){
                disconnectUser(clientList.get(clientList.size()-1));
            }
            appendLog("Server stopped!");
        }
    }

    public boolean connectUser(Client client){
        if (!work){
            return false;
        }
        clientList.add(client);
        return true;
    }

    public String getLog() {
        return logRepository.readLog(LOG_PATH);
    }

    public void disconnectUser(Client client){
        clientList.remove(client);
        if (client != null){
            client.disconnectFromServer();
        }
    }

    public void message(String text){
        if (!work){
            return;
        }
        text += "";
        appendLog(text);
        answerAll(text);
        logRepository.writeLog(LOG_PATH, text, true);
    }

    private void answerAll(String text){
        for (Client client: clientList){
            client.serverAnswer(text);
        }
    }

    private void appendLog(String text){
        this.view.writeLog(text);
    }
}

package su1cat.example.server;

public interface ServerView {
    void writeLog(String text);

    Server getServer();
}

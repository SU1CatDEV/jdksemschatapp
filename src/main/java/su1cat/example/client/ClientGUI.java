package su1cat.example.client;

import su1cat.example.server.Server;
import su1cat.example.server.ServerView;
import su1cat.example.server.ServerWindow;
import su1cat.example.errors.UserAlreadyExistsException;
import su1cat.example.errors.UserAuthenticationException;
import su1cat.example.errors.UserNotFoundException;
import su1cat.example.services.DatabaseService;
import su1cat.example.services.auth.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ClientGUI extends JFrame implements ClientView {
    private static final int WIDTH = 400;
    private static final int HEIGHT = 300;

    private JTextArea log;
    private JTextField tfIPAddress, tfPort, tfLogin, tfMessage;
    private JPasswordField password;
    private JButton btnLogin, btnRegister, btnSend;
    private JPanel headerPanel;

    private DatabaseService databaseService;

    private Client client;

    public ClientGUI(ServerView server){
        client = new Client(this, server.getServer());

        this.databaseService = new DatabaseService();

        setSize(WIDTH, HEIGHT);
        setResizable(false);
        setTitle("Chat client");

        createPanel();

        setVisible(true);
    }

    public void connectToServer() {
        if (client.connectToServer(tfLogin.getText())) {
            setVisibleHeaderPanel(false);
        }
    }

    public void answer(String text){
        appendLog(text);
    }

    public void disconnectFromServer() {
        headerPanel.setVisible(true);
        client.disconnectFromServer();
    }

    private void setVisibleHeaderPanel(boolean visible) {
        headerPanel.setVisible(visible);
    }

    private void appendLog(String text){
        log.append(text + "\n");
    }

    private void createPanel() {
        add(createHeaderPanel(), BorderLayout.NORTH);
        add(createLog());
        add(createFooter(), BorderLayout.SOUTH);
    }

    private Component createHeaderPanel(){
        headerPanel = new JPanel(new GridLayout(2, 3));
        tfIPAddress = new JTextField("127.0.0.1");
        tfPort = new JTextField("8189");
        tfLogin = new JTextField("username");
        password = new JPasswordField("");
        btnRegister = new JButton("register");
        btnLogin = new JButton("login");

        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    User user = databaseService.registerUser(tfLogin.getText(), new String(password.getPassword()));
                    appendLog("Registered!");
                } catch (UserAlreadyExistsException err) {
                    appendLog("User already exists!");
                }
            }
        });

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    User user = databaseService.authenticateUser(tfLogin.getText(), new String(password.getPassword()));
                    connectToServer();
                } catch (UserAuthenticationException err) {
                    appendLog("Wrong password!");
                } catch (UserNotFoundException err) {
                    appendLog("No such user!");
                }
            }
        });

        headerPanel.add(tfIPAddress);
        headerPanel.add(tfPort);
        headerPanel.add(btnRegister);
        headerPanel.add(tfLogin);
        headerPanel.add(password);
        headerPanel.add(btnLogin);

        return headerPanel;
    }

    private Component createLog(){
        log = new JTextArea();
        log.setEditable(false);
        return new JScrollPane(log);
    }

    private void message(){
        client.sendMessage(tfMessage.getText());
        tfMessage.setText("");
    }

    private Component createFooter() {
        JPanel panel = new JPanel(new BorderLayout());
        tfMessage = new JTextField();
        tfMessage.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (e.getKeyChar() == '\n'){
                    message();
                }
            }
        });
        btnSend = new JButton("send");
        btnSend.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                message();
            }
        });
        panel.add(tfMessage);
        panel.add(btnSend, BorderLayout.EAST);
        return panel;
    }

    @Override
    protected void processWindowEvent(WindowEvent e) {
        if (e.getID() == WindowEvent.WINDOW_CLOSING){
            disconnectFromServer();
        }
        super.processWindowEvent(e);
    }

    @Override
    public void sendMessage(String message) {
        appendLog(message);
    }
}

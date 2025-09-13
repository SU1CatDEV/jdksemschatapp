package su1cat.example.repository;

import su1cat.example.services.auth.SaltedPassword;
import su1cat.example.services.auth.User;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;

public class UsersRepository {
    public HashMap<String, SaltedPassword> readDatabase(String databasePath) {
        StringBuilder stringBuilder = new StringBuilder();

        try (FileReader reader = new FileReader(databasePath)){
            int c;
            String currentUsername = "";
            String currentSalt = "";
            HashMap<String, SaltedPassword> users = new HashMap<>();
            while ((c = reader.read()) != -1){
                char c1 = (char) c;
                if (c1 == ':') {
                    if ((char) reader.read() == ' ') {
                        currentUsername = stringBuilder.toString();
                    }
                    stringBuilder.setLength(0);
                } else if (c1 == ',') {
                    if ((char) reader.read() == ' ') {
                        currentSalt = stringBuilder.toString();
                    }
                    stringBuilder.setLength(0);
                } else if (c1 == '\n') {
                    users.put(currentUsername, new SaltedPassword(currentSalt, stringBuilder.toString()));
                    stringBuilder.setLength(0);
                } else {
                    stringBuilder.append(c1);
                }
            }
            users.put(currentUsername, new SaltedPassword(currentSalt, stringBuilder.toString()));
            return users;
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public void registerUser(String databasePath, User user) {
        try (FileWriter writer = new FileWriter(databasePath, true)){
            writer.write("\n");
            writer.write(user.getUsername() + ": " + user.getPassword().getSalt() + ", " + user.getPassword().getSaltedPassword());
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}

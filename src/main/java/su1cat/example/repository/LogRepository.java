package su1cat.example.repository;

import java.io.FileReader;
import java.io.FileWriter;

public class LogRepository {
    public String readLog(String logPath) {
        StringBuilder stringBuilder = new StringBuilder();
        try (FileReader reader = new FileReader(logPath)){
            int c;
            while ((c = reader.read()) != -1){
                stringBuilder.append((char) c);
            }
            stringBuilder.delete(stringBuilder.length()-1, stringBuilder.length());
            return stringBuilder.toString();
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public void writeLog(String logPath, String text, boolean append) {
        try (FileWriter writer = new FileWriter(logPath, append)){
            writer.write(text);
            writer.write("\n");
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}

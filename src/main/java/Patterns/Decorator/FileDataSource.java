package Patterns.Decorator;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileDataSource implements DataSource {
    private String fileName;

    public FileDataSource(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void writeData(String data) {
        Path path = Path.of(fileName);
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            writer.write(data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String readData() {
        String data = "";
        Path path = Path.of(fileName);
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            data = reader.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return data;
    }
}

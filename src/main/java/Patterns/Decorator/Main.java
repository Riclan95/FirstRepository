package Patterns.Decorator;

public class Main {

    public static void main(String[] args) {
        String text = "Hello World!";
        DataSource source = new FileDataSource("C:\\Users\\sulto\\IdeaProjects\\FirstRepository\\src\\main\\java\\Patterns\\Decorator\\Test");
        DataSourceDecorator dsd = new CompressionDecorator(new EncryptionDecorator(source));
        dsd.writeData(text);

        System.out.println("-Input: " + text);
        System.out.println("-Encoded: " + source.readData());
        System.out.println("-Decoded: " + dsd.readData());
    }
}

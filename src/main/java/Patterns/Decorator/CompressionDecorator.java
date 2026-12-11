package Patterns.Decorator;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;

public class CompressionDecorator extends DataSourceDecorator {
    private int compLevel = 6;

    public CompressionDecorator(DataSource dataSource) {
        super(dataSource);
    }

    public int getCompLevel() {
        return compLevel;
    }

    public void setCompLevel(int compLevel) {
        this.compLevel = compLevel;
    }

    @Override
    public void writeData(String data) {
        super.writeData(compress(data));
    }

    @Override
    public String readData() {
        return decompress(super.readData());
    }

    private String compress(String data) {
        byte[] bytes = data.getBytes();
        ByteArrayOutputStream baos = new ByteArrayOutputStream(512);
        try (DeflaterOutputStream dos = new DeflaterOutputStream(baos, new Deflater(compLevel))) {
                dos.write(bytes);

        } catch (IOException e) {
            return null;
        }
        return Base64.getEncoder().encodeToString(baos.toByteArray());
    }

    private String decompress(String data) {
        byte[] bytes = Base64.getDecoder().decode(data);

        try (InflaterInputStream iis = new InflaterInputStream(new ByteArrayInputStream(bytes));
             ByteArrayOutputStream bout = new ByteArrayOutputStream(512)) {
                int b;
                while ((b = iis.read()) != -1) {
                    bout.write(b);
                }
                return new String(bout.toByteArray());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}

package base64;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

public class Main {
    public static void main(String[] args) throws IOException {
        Base64.Encoder encoder = Base64.getEncoder();
        Base64.Decoder decoder = Base64.getDecoder();
        byte[] encode = encoder.encode("Hello World".getBytes());
        byte[] decode = decoder.decode(encode);

        System.out.println(new String(encode));
        System.out.println(new String(decode));

        /*Base64.Encoder encoder1 = Base64.getEncoder();
        byte[] encode1 = Files.readAllBytes(Path.of("music.mp3"));
        Files.writeString(Path.of("music.txt"), encoder1.encodeToString(encode1));*/
        String data =Files.readString(Path.of("music.txt"));
        Files.write(Path.of("music.mp3"), decoder.decode(data));
    }
}

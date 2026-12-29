package gr.aueb.cf.ch9;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * Demonstrates the usage of java.nio package for reading and writing files.
 */
public class NioreadWrite {

    public static void main(String[] args) {
        Path fd = Path.of("C:\\Users\\eleft\\OneDrive\\Υπολογιστής\\HelloWorld.txt");
        Path source = Path.of("C:\\Users\\eleft\\OneDrive\\Υπολογιστής\\Πάσο Γεωργίας.png");
        Path target = Path.of("C:\\Users\\eleft\\OneDrive\\Υπολογιστής\\Πάσο Γεωργίας_copy.png");


        try {
            textReader(fd);
            textWriter(fd);
            binaryReadWrite(source, target);
        } catch (IOException e) {
            System.err.println("An error occured: " + e.getMessage());
        }

    }

    public static void textWriter(Path path) throws IOException {
        Files.createDirectories(path.getParent());
        Files.writeString(path,
                "Hello World!",
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);

//                StandardOpenOption.WRITE,
//                StandardOpenOption.TRUNCATE_EXISTING)
    }

    public static void textReader(Path path) throws IOException {
        String content = Files.readString(
                path,
                StandardCharsets.UTF_8
        );

        System.out.println(content);
    }

    public static void binaryReadWrite(Path source, Path target) throws IOException {

        try (var sourceStream = Files.newInputStream(source);
             var targetStream = Files.newOutputStream(target);) {

            sourceStream.transferTo(targetStream);

        }


    }
}

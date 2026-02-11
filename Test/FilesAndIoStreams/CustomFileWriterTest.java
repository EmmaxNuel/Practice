package FilesAndIoStreams;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class CustomFileWriterTest {

    @Test
    void testCanWriteToFile() throws IOException {
        CustomFileWriter customFileWriter = new CustomFileWriter();
        String fileLocation = "C:\\Users\\DELL\\OneDrive\\Desktop\\Practice\\Practice";
        String fileName = "practice.json";
        Path path = Path.of(fileLocation,fileName);
        String json = """
                {
                    "name" : "Naruto",
                    "age"  : 16,
                    "country" : "Japan"
                }""";
        CustomFileWriter.writeJsonToFile(path,json);
        String dataFromFile = Files.readString(path);
        assertEquals(json,dataFromFile);
    }

    @Test
    void testCanWriteYamlToFile() throws IOException {
        CustomFileWriter customFileWriter = new CustomFileWriter();
        String fileLocation = "C:\\Users\\DELL\\OneDrive\\Desktop\\Practice\\Practice";
        String fileName = "practice2.yaml";
        Path path = Path.of(fileLocation,fileName);
        String yaml = """
                name: "Naruto"
                age: 16
                country: "Japan"
                """;

        customFileWriter.writeYamlToFile(path,yaml);
        String dataFromFile = Files.readString(path);
        assertEquals(yaml,dataFromFile);
    }


}
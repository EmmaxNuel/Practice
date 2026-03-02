package Serialization;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

class PostSerializerTest {

    @Test
    void serializeTest() {
        String content = "Hello World!";
        String id = "abcde";
        String author = "Emmanuel olatunji";
        Post post = new Post(content, id, author);
        PostSerializer.serialize(post);
    }

    @Test
    void testCanSerialize() {
        String content = "Hello World!";
        String id = "abcde";
        String author = "Emmanuel olatunji";

        Post post = new Post(content, id, author);
        String fileLocation = "C:\\Users\\DELL\\OneDrive\\Desktop\\Practice\\Practice\\src\\Serialization";
        String fileName = "post";
        Path path = Paths.get(fileLocation,fileName);
        PostSerializer.serialize(post, path);
    }

    @Test
    void testCanDeserialize() {
        String fileLocation = "C:\\Users\\DELL\\OneDrive\\Desktop\\Practice\\Practice\\src\\Serialization";
        String fileName = "post";

        Path path = Paths.get(fileLocation, fileName);
        Post post = PostDeserializer.deserialize(path);

        System.out.println(post);
        assertNotNull(post);

        assertEquals("Emmanuel olatunji", post.getAuthor());
        assertEquals("Hello World!", post.getContent());
        assertEquals("abcde", post.getId());
    }
}


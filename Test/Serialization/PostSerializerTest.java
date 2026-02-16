package Serialization;

import org.junit.jupiter.api.Test;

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
}
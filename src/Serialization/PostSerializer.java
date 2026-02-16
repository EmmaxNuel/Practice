package Serialization;

import java.io.IOException;
import java.io.ObjectOutputStream;

public class PostSerializer {
    public static void serialize(Post post) {
        try(var objectOutputStream =
                    new ObjectOutputStream(System.out);){
            objectOutputStream.writeObject(post);
        }catch(IOException ex){
            ex.printStackTrace();
        }
    }
}

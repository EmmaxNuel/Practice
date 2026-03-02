package Serialization;

import java.io.Serializable;

public class Post implements Serializable {
    private static final long serialVersionUID = 8740358466959424086L;
    private String content;
    private String id;
    private String author;


    public Post(String content, String id, String author) {
        this.content = content;
        this.id = id;
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public String getContent() {
        return  content;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Post{" +
                "content='" + content + '\'' +
                ", id='" + id + '\'' +
                ", author='" + author + '\'' +
                '}';
    }
}

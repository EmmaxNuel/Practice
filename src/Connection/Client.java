package Connection;

import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("Waiting for sender on port 5000...");

            try (Socket socket = serverSocket.accept();
                 DataInputStream dis = new DataInputStream(socket.getInputStream())) {

                String fileName = dis.readUTF();
                long fileSize = dis.readLong();
                File file = new File("received_" + fileName);

                try (FileOutputStream fos = new FileOutputStream(file)) {
                    byte[] buffer = new byte[4096];
                    int bytesRead;
                    long totalRead = 0;
                    while (totalRead < fileSize && (bytesRead = dis.read(buffer)) != -1) {
                        fos.write(buffer, 0, bytesRead);
                        totalRead += bytesRead;
                    }
                }
                System.out.println("File received: " + file.getAbsolutePath());
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
}

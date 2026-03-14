import java.net.*;
import java.io.*;
import java.util.*;

public class Server {

    static Vector<ClientHandler> clients = new Vector<>();

    public static void main(String[] args) throws Exception {

        ServerSocket serverSocket = new ServerSocket(1234);
        System.out.println("Server started...");

        while(true){

            Socket socket = serverSocket.accept();
            System.out.println("New client connected");

            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

            ClientHandler client = new ClientHandler(socket, dis, dos);

            Thread t = new Thread(client);
            clients.add(client);

            t.start();
        }
    }
}

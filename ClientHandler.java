import java.net.*;
import java.io.*;

class ClientHandler implements Runnable {

    Socket socket;
    DataInputStream dis;
    DataOutputStream dos;

    public ClientHandler(Socket socket, DataInputStream dis, DataOutputStream dos){

        this.socket = socket;
        this.dis = dis;
        this.dos = dos;
    }

    public void run(){

        String message;

        try{

            while(true){

                message = dis.readUTF();

                if(message.equals("exit")){
                    socket.close();
                    break;
                }

                for(ClientHandler client : Server.clients){
                    client.dos.writeUTF(message);
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}

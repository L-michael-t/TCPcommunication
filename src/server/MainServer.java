package server;
import java.io.IOException;
import java.net.Socket;

public class MainServer {
    public static void main(String[] args) {

        int porta = 12345;
        Server server;

        try {
            server = new Server(porta);
            System.out.println("server in ascolto");
            Socket socket =server.attendi();
            System.out.println("server connesso al client");
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }


    }
    }


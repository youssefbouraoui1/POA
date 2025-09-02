package net.Bouraoui.TP4.TicTacToe1;

import java.io.IOException;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Serveur {

    public static void main(String[] args) throws IOException {


        ServerSocket listener = new ServerSocket(80);
        ArrayList<Socket> sockets = new ArrayList<>();
        int i=0;
        while (true) {
            Socket socket = listener.accept();
            sockets.add(socket);
            OutputStream os = socket.getOutputStream();
            i = sockets.size();
            if(i==1){
                os.write(("X\n").getBytes());
            }
            else if(i==2){
                os.write(("O\n").getBytes());
            }

            new Thread(new JoueurHandler(sockets , socket)).start();

        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author golej
 */
public class PokreniServer extends Thread {
    private ServerSocket serversSocket;
    private boolean kraj=false;

    @Override
    public void run() {
        try {
            serversSocket=new ServerSocket(9000);
            System.out.println("soket otvoren");
            while(!kraj){
                Socket socket=serversSocket.accept();
                System.out.println("Klijent povezan");
                ObradaKlijentskihZahteva okz=new ObradaKlijentskihZahteva(socket);
                controller.Controller.getInstance().getHandleri().add(okz);
                okz.start();
            }
        } catch (IOException ex) {
            System.out.println("klijent odvezan");
        }
    }
    
    
}

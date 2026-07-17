/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import niti.ObradaKlijentskihZahteva;

/**
 *
 * @author lukak
 */
public class Server extends Thread{
    
    private boolean kraj = false;
    private  ServerSocket serverSocket;
    private List<ObradaKlijentskihZahteva> klijenti;
    private static Server instance;
    public static Server getInstance(){
        if(instance == null)
            instance = new Server();
        return instance;
    }
    private Server() {
        klijenti = new ArrayList<>();
    }

    @Override
    public void run() {
    try {
        serverSocket = new ServerSocket(9000);

        while (!kraj) {
            try {
                Socket socket = serverSocket.accept();
                System.out.println("klijent je povezan");

                ObradaKlijentskihZahteva okz = new ObradaKlijentskihZahteva(socket);
                
                //klijenti.add(okz);
                okz.start();

            } catch (IOException e) {
                if (kraj) {
                    System.out.println("Server je zaustavljen.");
                } else {
                    e.printStackTrace();
                }
                break; 
            }
        }

    } catch (IOException ex) {
        ex.printStackTrace();
    }
}
    
    
    
    
    
    public void zaustaviServer(){
        try {
            kraj = true;
            for (ObradaKlijentskihZahteva obradaKlijentskihZahteva : klijenti) {
                obradaKlijentskihZahteva.prekiniNit();
            }
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close(); 
            }

        } catch (IOException ex) {
            ex.printStackTrace();       
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public List<ObradaKlijentskihZahteva> getKlijenti() {
        return klijenti;
    }
    
}

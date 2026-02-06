/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import transfer.KlijentskiZahtev;
import transfer.ServerskiOdgovor;

/**
 *
 * @author golej
 */
public class Komunikacija {
    private static Komunikacija instance;
    private Socket s;
    private ObjectOutputStream oos;
    private ObjectInputStream ois;

    private Komunikacija() {
        try {
            s=new Socket("localhost", 9000);
            oos=new ObjectOutputStream(s.getOutputStream());
            ois=new ObjectInputStream(s.getInputStream());
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static Komunikacija getInstance(){
        if(instance==null)
            instance=new Komunikacija();
        return instance;
    }
    
    public void posaljiZahtev(KlijentskiZahtev kz){
        try {
            oos.writeObject(kz);
            oos.flush();
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public ServerskiOdgovor primiOdgovor(){
        try {
            return (ServerskiOdgovor) ois.readObject();
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
    public  void close(){
     try{
         if(s!=null){
             s.close();
         }
     }catch(Exception e){
     
     }   
    }
}

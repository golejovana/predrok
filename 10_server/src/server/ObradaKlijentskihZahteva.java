/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import controller.Controller;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Korisnik;
import transfer.KlijentskiZahtev;
import transfer.ServerskiOdgovor;

/**
 *
 * @author golej
 */
public class ObradaKlijentskihZahteva extends Thread {

    private Socket s;
    private ObjectOutputStream oos;
    private ObjectInputStream ois;
    private Korisnik ulogovaniKorisnik = null;

    public ObradaKlijentskihZahteva(Socket s) {
        try {
            this.s = s;
            oos = new ObjectOutputStream(s.getOutputStream());
            ois = new ObjectInputStream(s.getInputStream());
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void run() {
        try {
            while (true) {
                KlijentskiZahtev kz = primiZahtev();
                ServerskiOdgovor so = new ServerskiOdgovor();
                switch (kz.getOperacija()) {
                    case operacije.Operacije.LOGIN:
                        Korisnik k = (Korisnik) kz.getParam();
                        if (Controller.getInstance().getUlogovani().size() >= 3) {
                            so.setOdgovor(null);
                            so.setPoruka("Server pun");
                            break;
                        }
                        if (Controller.getInstance().vecUlogovan(k)) {
                            so.setOdgovor(null);
                            so.setPoruka("Korisnik vec ulogovan");
                            break;
                        }
                        Korisnik u = Controller.getInstance().login(k);
                        if (u == null) {
                            so.setOdgovor(null);
                            so.setPoruka("Korisnik ne postoji u listi");
                        } else {
                            so.setOdgovor(u);
                            so.setPoruka("uspeh");
                            ulogovaniKorisnik = u;
                        }
                        break;

                    case operacije.Operacije.KOMANDA:
                        String line = (String) kz.getParam();
                        String odgovor = controller.Controller.getInstance().komanda(line, ulogovaniKorisnik);
                        so.setOdgovor(odgovor);
                        break;
                    default:
                        System.out.println("na");
                        ;
                }

                posaljiOdgovor(so);

            }
        } catch (Exception e) {
            Controller.getInstance().getHandleri().remove(this);
        }
    }

    public KlijentskiZahtev primiZahtev() {
        try {
            return (KlijentskiZahtev) ois.readObject();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public void posaljiOdgovor(ServerskiOdgovor so) {
        try {
            oos.writeObject(so);
            oos.flush();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void posaljiPoruku(String tekst) {
        ServerskiOdgovor so = new ServerskiOdgovor();
        so.setOdgovor(tekst);
        so.setPoruka("PORUKA");
        posaljiOdgovor(so);
    }

    public Korisnik getUlogovaniKorisnik() {
        return ulogovaniKorisnik;
    }

}

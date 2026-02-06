/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import form.ServerskaForma;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.Korisnik;
import server.ObradaKlijentskihZahteva;

/**
 *
 * @author golej
 */
public class Controller {

    private static Controller instance;
    private List<Korisnik> korisnici = new ArrayList<>();
    private List<Korisnik> ulogovani = new ArrayList<>();
    private ServerskaForma sf;

    private List<ObradaKlijentskihZahteva> handleri = new ArrayList<>();

    public List<Korisnik> getKorisnici() {
        return korisnici;
    }

    public List<Korisnik> getUlogovani() {
        return ulogovani;
    }

    public void setSf(ServerskaForma sf) {
        this.sf = sf;
    }

    private Controller() {
        Korisnik k = new Korisnik("jocicoci");
        Korisnik k1 = new Korisnik("milance");
        Korisnik k2 = new Korisnik("popa");
        Korisnik k3 = new Korisnik("beba");

        korisnici.add(k);
        korisnici.add(k1);
        korisnici.add(k2);
        korisnici.add(k3);
    }

    public static Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }

    public Korisnik login(Korisnik k) {
        for (Korisnik korisnik : korisnici) {
            if (korisnik.getKorisnickoIme().equals(k.getKorisnickoIme())) {
                korisnik.setUlogovan(true);
                ulogovani.add(korisnik);
                System.out.println("ulogovani: " + ulogovani);
                sf.osveziTabelu();
                return korisnik;
            }
        }
        return null;
    }

    public boolean vecUlogovan(Korisnik k) {
        for (Korisnik u : ulogovani) {
            if (u.getKorisnickoIme().equals(k.getKorisnickoIme())) {
                return true;
            }
        }
        return false;
    }

    public String komanda(String line, Korisnik ulogovaniKorisnik) {
        String[] p = line.split(" ");
        String cmd = p[0];

        switch (cmd) {
            case "ADD":
                int a = Integer.parseInt(p[1]);
                int b = Integer.parseInt(p[2]);
                return "SUM " + (a + b);

            case "DATE":
                return "current date: " + LocalDate.now().toString();

            case "MIN":
                int min = Integer.MAX_VALUE;
                int max = Integer.MIN_VALUE;
                for (int i = 3; i < p.length; i++) {
                    int x = Integer.parseInt(p[i]);
                    if (x > max) {
                        max = x;
                    }
                    if (x < min) {
                        min = x;
                    }
                }
                return "MIN " + min + "  MAX " + max;

            case "LOGOUT":
                String ime = p[1];
                Korisnik k = new Korisnik(ime);
                logout(k);
                return ime + " se odjavio";
            case "SEND":
                if (p.length < 3) {
                    return "ERROR: SEND ime poruka";
                }

                String to = p[1];

                String msg = "";
                for (int i = 2; i < p.length; i++) {
                    msg = msg + p[i] + " ";
                }

                ObradaKlijentskihZahteva target
                        = Controller.getInstance().nadjiHandlerPoUsername(to);

                if (target == null) {
                    return "ERROR: korisnik ne postoji ili nije ulogovan";
                }

                target.posaljiPoruku(
                        "FROM " + ulogovaniKorisnik.getKorisnickoIme() + ": " + msg
                );

                return "SEND OK";

            default:
                return "na";
        }
    }

    public void logout(Korisnik k) {
        for (Korisnik korisnik : korisnici) {
            if (korisnik.getKorisnickoIme().equals(k.getKorisnickoIme())) {
                korisnik.setUlogovan(false);
                ulogovani.remove(korisnik);
                sf.osveziTabelu();
                break;
            }
        }
    }

    public ObradaKlijentskihZahteva nadjiHandlerPoUsername(String username) {
        for (ObradaKlijentskihZahteva h : handleri) {
            if (h.getUlogovaniKorisnik() != null
                    && h.getUlogovaniKorisnik().getKorisnickoIme().equals(username)) {
                return h;
            }
        }
        return null;
    }

    public List<ObradaKlijentskihZahteva> getHandleri() {
        return handleri;
    }

}

package thread;

import form.KlijentskaForma;
import komunikacija.Komunikacija;
import transfer.ServerskiOdgovor;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author golej
 */
public class NitPrijem extends Thread {

    private KlijentskaForma kf;
    private boolean radi = true;

    public NitPrijem(KlijentskaForma kf) {
        this.kf = kf;
    }

    @Override
    public void run() {
        while (radi) {
            ServerskiOdgovor so = Komunikacija.getInstance().primiOdgovor();
            if (so == null) {
                break;
            }

            String rez = (so.getOdgovor() != null) ? so.getOdgovor().toString() : so.getPoruka();
            
            kf.dodajPoruku(rez);

        }
    }

    public void zaustavi() {
        radi = false;
    }
}

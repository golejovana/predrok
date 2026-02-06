/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import form.KlijentskaForma;
import transfer.ServerskiOdgovor;

/**
 *
 * @author golej
 */
public class NitPrijem extends Thread {
    KlijentskaForma kf;

    public NitPrijem(KlijentskaForma kf) {
        this.kf = kf;
    }

    @Override
    public void run() {
        while(true){
            ServerskiOdgovor so=Komunikacija.getInstance().primiOdgovor();
            if(so==null) break;
            String text="";
            if(so.getOdgovor()!=null){
                text=so.getOdgovor().toString();
            }else if (so.getPoruka() != null) {
                text = so.getPoruka();
            }
            String t=text;
            kf.dodajPoruku(t);
            
            
        }
    }
    
    
}

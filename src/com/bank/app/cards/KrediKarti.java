package com.bank.app.cards;

import com.bank.app.accounts.Hesap;

import java.util.Random;

public class KrediKarti {
    Random random = new Random();
    String kartNumarasi;
    double limit;
    double guncelBorc;
    double kullanilabilirLimit;
    public KrediKarti(double limit)
    {
   kartNumarasi = Integer.toString(random.nextInt(900000000)+100000000);
    this.limit = limit;
    }
    public String getKartNumarasi(){
        return kartNumarasi;
    }

    public double getGuncelBorc() {
        return guncelBorc;
    }
    public double getLimit() {
        return limit;
    }
    public double getKullanilabilirLimit(){
        kullanilabilirLimit = limit - guncelBorc;
        return kullanilabilirLimit;
    }
    public void setGuncelBorc(double guncelBorc) {
         this.guncelBorc=guncelBorc;
    }
    public void setLimit(double limit) {
        this.limit = limit;
    }

    void krediKartiBorcOdeme(Hesap odeyen, KrediKarti odenen, double miktar)
    {
        odeyen.setBakiye(miktar,'-');
        odenen.guncelBorc -=miktar;
    }
}

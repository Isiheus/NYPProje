package com.bank.app.cards;

import com.bank.app.accounts.Hesap;

import java.util.Random;

public class KrediKarti {
    Random random = new Random();
    String kartNumarasi;
    double limit;
    double guncelBorc;
    double kullanilabilirLimit;
    public KrediKarti()
    {
   kartNumarasi = Integer.toString(random.nextInt(900000000)+100000000);

    }

    public double getGuncelBorc() {
        return guncelBorc;
    }

    void krediKartiBorcOdeme(Hesap odeyen, KrediKarti odenen, double miktar)
    {
        odeyen.setBakiye(miktar,'-');
        odenen.guncelBorc -=miktar;
    }
}

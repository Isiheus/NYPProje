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
   kartNumarasi = Integer.toString(random.nextInt(900000000)+100000000);//100000000den 999999999 kadar rastgele sayı oluşturup stringe dönüştürür
    this.limit = limit;
    }
    public String getKartNumarasi()//sonuç olarak kart numarasını döndürür
    {
        return kartNumarasi;
    }

    public double getGuncelBorc() //Sonuç olarak güncel borç miktarını döndürür
    {
        return guncelBorc;
    }
    public double getLimit() //sonuç olarak kart limitini döndürür
    {
        return limit;
    }
    public double getKullanilabilirLimit()//kullanılabilir kart limitini hesaplar ve döndürür
    {
        kullanilabilirLimit = limit - guncelBorc;
        return kullanilabilirLimit;
    }
    public void setGuncelBorc(double guncelBorc, char islem) //güncel borç miktarını değiştirir
    {
        if (islem=='+')
            this.guncelBorc+=guncelBorc;
        else if (islem=='-')
        this.guncelBorc-=guncelBorc;
    }
    public void setLimit(double limit)//kart limitini değiştirir
    {
        this.limit = limit;
    }
}

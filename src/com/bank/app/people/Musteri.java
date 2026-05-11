package com.bank.app.people;

import com.bank.app.accounts.Hesap;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;

import java.util.ArrayList;
import java.util.Random;

public class Musteri extends Kisi
{
    Random random = new Random();
    String musteriNumarasi;
    ArrayList<Hesap> hesaplar = new ArrayList<>();
    ArrayList<KrediKarti> krediKartlari = new ArrayList<>();


    Musteri()
    {
    musteriNumarasi = Integer.toString(random.nextInt(1000));
    }

    public String getMusteriNumarasi() {
        return musteriNumarasi;
    }
    

    void hesapEkle(String hesapTuru)
    {
        if(hesapTuru=="vadesiz")
        {
            Hesap yeniHesap = new VadesizHesap();
            hesaplar.add(yeniHesap);
        }
        else if(hesapTuru=="yatirim")
        {
            Hesap yeniHesap = new YatirimHesabi();
            hesaplar.add(yeniHesap);
        }
        else
        {System.out.println("Geçersiz hesap türü");}
    }
    void krediKartiEkle()
    {
    KrediKarti kart = new KrediKarti();
    krediKartlari.add(kart);
    }
    void hesapSil(int index)
    {
        if (hesaplar.get(index).getBakiye()==0)
        {

        }
        else
        {
        System.out.println("Lütfen öncelikle bakiyenizi başka bir hesaba aktarınız.");
        }
    }
    void krediKartiSil(int index)
    {
        if (krediKartlari.get(index).getGuncelBorc()==0)
        {

        }
        else
        {
            System.out.println("Lütfen öncelikle borç ödemesi yapınız");
        }
    }
}

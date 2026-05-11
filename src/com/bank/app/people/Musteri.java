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
   public ArrayList<Hesap> hesaplar = new ArrayList<>();
    public ArrayList<KrediKarti> krediKartlari = new ArrayList<>();


    public Musteri(String ad, String soyad, String email)
    {
        super(ad, soyad, email);
    musteriNumarasi = Integer.toString(random.nextInt(1000));
    }

    public String getMusteriNumarasi() {
        return musteriNumarasi;
    }
    

    public void hesapEkle(String hesapTuru)
    {
        if(hesapTuru=="vadesiz")
        {
            Hesap yeniHesap = new VadesizHesap();
            hesaplar.add(yeniHesap);
            System.out.println("Vadesiz hesap oluşturuldu.");
        }
        else if(hesapTuru=="yatirim")
        {
            YatirimHesabi yeniHesap = new YatirimHesabi();
            hesaplar.add(yeniHesap);
            System.out.println("Yatırım hesabı oluşturuldu.");
        }
        else
        {System.out.println("Geçersiz hesap türü");}
    }
   public void krediKartiEkle(double limit)
    {
    KrediKarti kart = new KrediKarti(limit);
    krediKartlari.add(kart);
        System.out.println("Kart oluşturuldu.");
    }
   public void hesapSil(int index)
    {
        if (hesaplar.get(index).getBakiye()==0)
        {
            hesaplar.remove(index);
            System.out.println("Hesap silindi.");
        }
        else
        {
        System.out.println("Lütfen öncelikle bakiyenizi başka bir hesaba aktarınız.");
        }
    }
    public void krediKartiSil(int index)
    {
        if (krediKartlari.get(index).getGuncelBorc()==0)
        {
            krediKartlari.remove(index);
            System.out.println("Kart silindi.");
        }
        else
        {
            System.out.println("Lütfen öncelikle borç ödemesi yapınız");
        }
    }
}

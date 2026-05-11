package com.bank.app.people;

import com.bank.app.accounts.Hesap;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;

import java.util.ArrayList;
import java.util.Random;

public class Musteri extends Kisi//Kisi sınıfıdan miras alır
{
    Random random = new Random();
    String musteriNumarasi;
   public ArrayList<Hesap> hesaplar = new ArrayList<>();
    public ArrayList<KrediKarti> krediKartlari = new ArrayList<>();


    public Musteri(String ad, String soyad, String email)//Müşteri sınıfında nesne oluşturur
    {
        super(ad, soyad, email);//Miras aldığı Kisi sınıfının constructorını çağırır
    musteriNumarasi = Integer.toString(random.nextInt(1000));//0-999 aralığında rastgele sayı oluşturup stringe dönüştürür
        System.out.println(musteriNumarasi + " müşteri numaralı adı " +ad +" soyadı " + soyad +  " olan bir müşteri oluşturuldu" );
    }

    public String getMusteriNumarasi() //sonuç olarak müşteri numarasını döndürür
    {
        return musteriNumarasi;
    }
    

    public void hesapEkle(String hesapTuru)//Müşterinin hesaplar arraylistine yeni hesap oluşturup ekler
    {
        if(hesapTuru=="vadesiz")//oluşturulacak hesabın türünü belirler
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
   public void krediKartiEkle(double limit)//Müşterinin kredi kartı arraylistine kredi kartı ekler
    {
    KrediKarti kart = new KrediKarti(limit);
    krediKartlari.add(kart);
        System.out.println(limit + "TL limitli kart oluşturuldu.");
    }
   public void hesapSil(int index)//Müşterinin indexi verilen hesabını siler
    {
        if (hesaplar.get(index).getBakiye()==0)
        {
            hesaplar.remove(index);
            System.out.println("Hesap silindi.");
        }
        else//bakiyesi 0 değilse uyarı verir
        {
        System.out.println("Lütfen öncelikle bakiyenizi başka bir hesaba aktarınız.");
        }
    }
    public void krediKartiSil(int index)//müşterinin indexi verilen kartını siler
    {
        if (krediKartlari.get(index).getGuncelBorc()==0)
        {
            krediKartlari.remove(index);
            System.out.println("Kart silindi.");
        }
        else//borcu varsa uyarı verir
        {
            System.out.println("Lütfen öncelikle borç ödemesi yapınız");
        }
    }
}

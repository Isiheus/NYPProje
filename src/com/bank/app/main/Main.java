package com.bank.app.main;

import com.bank.app.people.BankaPersoneli;
import com.bank.app.people.Kisi;
import com.bank.app.people.Musteri;
import com.bank.app.accounts.Hesap;
import com.bank.app.accounts.YatirimHesabi;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BankaPersoneli personel = new BankaPersoneli("Ahmet","me","mail");
        Musteri musteri = new Musteri("Ahmet","me","mail");
        musteri.hesapEkle("vadesiz");
        musteri.hesapEkle("yatirim");
        musteri.hesaplar.get(0).setBakiye(5000,'+');
        System.out.println(musteri.hesaplar.get(0).getBakiye());
        System.out.println(musteri.hesaplar.get(0).getIban());
        System.out.println(musteri.hesaplar.get(1).getIban());
        System.out.println(musteri.getMusteriNumarasi());
        System.out.println(personel.getPersonelId());
        musteri.krediKartiEkle(50);
        musteri.krediKartiEkle(500);

        System.out.println(musteri.krediKartlari.get(0).getKartNumarasi());
        System.out.println(musteri.krediKartlari.get(1).getKartNumarasi());
        System.out.println(musteri.krediKartlari.get(0).getGuncelBorc());
        System.out.println(musteri.krediKartlari.get(1).getGuncelBorc());
        System.out.println(musteri.krediKartlari.get(0).getLimit());
        System.out.println(musteri.krediKartlari.get(1).getLimit());
        musteri.krediKartlari.get(1).setGuncelBorc(50,'+');
        System.out.println(musteri.krediKartlari.get(1).getKullanilabilirLimit());
        musteri.hesapSil(0);
        musteri.krediKartiSil(0);
        System.out.println(musteri.krediKartlari.get(0).getKullanilabilirLimit());
        if (musteri.hesaplar.get(1) instanceof YatirimHesabi c) { // Hem kontrol eder hem 'c' isminde değişken oluşturur
            c.paraEkle(5000);
        }
        System.out.println(musteri.hesaplar.get(1).getBakiye());

        }
    }
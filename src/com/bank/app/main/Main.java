package com.bank.app.main;

import com.bank.app.accounts.VadesizHesap;
import com.bank.app.people.BankaPersoneli;
import com.bank.app.people.Musteri;
import com.bank.app.accounts.YatirimHesabi;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BankaPersoneli personel = new BankaPersoneli("Ahmet","M","mail");
        Musteri musteri = new Musteri("Mehmet","A","mail");
        musteri.hesapEkle("vadesiz");
        musteri.hesapEkle("yatirim");
        musteri.hesapEkle("vadesiz");
        musteri.hesaplar.get(0).setBakiye(5000,'+');
        musteri.hesaplar.get(2).setBakiye(2000,'+');
        System.out.println("1. Hesap bakiyesi " + musteri.hesaplar.get(0).getBakiye());
        System.out.println("1. Hesap ibanı " + musteri.hesaplar.get(0).getIban());
        System.out.println("2. Hesap ibanı " + musteri.hesaplar.get(1).getIban());
        System.out.println("Müşteri numarası " + musteri.getMusteriNumarasi());
        System.out.println("Personel id " + personel.getPersonelId());
        musteri.krediKartiEkle(50);
        musteri.krediKartiEkle(500);
        musteri.krediKartlari.get(0).setLimit(5000);
        System.out.println("Para transferi öncesi göderen "+ musteri.hesaplar.get(0).getBakiye());
        System.out.println("Para transferi öncesi alan " + musteri.hesaplar.get(2).getBakiye());
        if (musteri.hesaplar.get(0) instanceof VadesizHesap c) { // Hesabın doğru alt sınıftan olup olmadığını kontrol eder
            c.paraTransferi(musteri.hesaplar.get(2),c,500);
        }
        System.out.println("Para transferi sonrası gönderen " + musteri.hesaplar.get(0).getBakiye());
        System.out.println("Para transferi sonrası alan " + musteri.hesaplar.get(2).getBakiye());



        System.out.println("1. Kredi kartı numarası " + musteri.krediKartlari.get(0).getKartNumarasi());
        System.out.println("2. Kredi kartı numarası " + musteri.krediKartlari.get(1).getKartNumarasi());
        System.out.println("1. Kart güncel borcu " + musteri.krediKartlari.get(0).getGuncelBorc());
        musteri.krediKartlari.get(1).setGuncelBorc(100,'+');
        System.out.println("2. Kart güncel borcu " + musteri.krediKartlari.get(1).getGuncelBorc());
        System.out.println("1. Kart limiti " + musteri.krediKartlari.get(0).getLimit());
        System.out.println("2. Kart limiti " + musteri.krediKartlari.get(1).getLimit());
        System.out.println("2. Kart kullanılabilir limiti " + musteri.krediKartlari.get(1).getKullanilabilirLimit());
        if (musteri.hesaplar.get(0) instanceof VadesizHesap c) { // Hesabın doğru alt sınıftan olup olmadığını kontrol eder
            c.krediKartiBorcOdeme(musteri.krediKartlari.get(1), 50);
        }
        System.out.println("Borç ödeme sonrası 2. Kart güncel borcu " + musteri.krediKartlari.get(1).getGuncelBorc());
        System.out.println("Borç ödeme sonrası 2. Kart kullanılabilir limiti " + musteri.krediKartlari.get(1).getKullanilabilirLimit());

        musteri.hesapSil(0);
        musteri.krediKartiSil(1);
        System.out.println("Para ekleme öncesi yatirim hesabi " + musteri.hesaplar.get(1).getBakiye());
        if (musteri.hesaplar.get(1) instanceof YatirimHesabi c) { // Hesabın doğru alt sınıftan olup olmadığını kontrol eder
            c.paraEkle(5000);
        }
        System.out.println("Para ekleme sonrası yatirim hesabi " + musteri.hesaplar.get(1).getBakiye());
        System.out.println("1. Hesabın türü " + musteri.hesaplar.get(0).getHesapTuru());
        System.out.println("2. Hesabın türü " + musteri.hesaplar.get(1).getHesapTuru());

        System.out.println("Para çekme öncesi yatirim hesabi " + musteri.hesaplar.get(1).getBakiye());
        if (musteri.hesaplar.get(1) instanceof YatirimHesabi c) { // Hesabın doğru alt sınıftan olup olmadığını kontrol eder
            c.paraCek(5000);
        }
        System.out.println("Para çekme sonrası yatirim hesabi " + musteri.hesaplar.get(1).getBakiye());
        musteri.hesapSil(1);
        musteri.krediKartiSil(0);
        }
    }
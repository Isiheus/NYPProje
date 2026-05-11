package com.bank.app.accounts;

import com.bank.app.cards.KrediKarti;

public class VadesizHesap extends Hesap//Hesap sınıfıdan miras alır
{
    String hesapTuru = "vadesiz";

    public String getHesapTuru() //sonuç olarak hesap türünü döndürür
    {
        return hesapTuru;
    }



    public void paraTransferi(Hesap alici, Hesap gonderen, double miktar)//2 hesap arası para transferi yapar
    {
        if(gonderen.getBakiye()>=miktar)//gönderen hesapta yeterli bakiye olup olmadığını kontrol eder
        {
            gonderen.setBakiye(miktar,'-');
            alici.setBakiye(miktar,'+');
        }
    }
    public void krediKartiBorcOdeme(KrediKarti kart, double miktar)//Borcu öder gerekli miktarı bakiyeden düşer
    {
        if(this.getBakiye()>=miktar)//hesapta yeterli bakiye olup olmadığını kontrol eder
        {
        this.setBakiye(miktar,'-');
        kart.setGuncelBorc(miktar, '-');
        }
        else{
            System.out.println("Yetersiz Bakiye!!!");
    }
    }
}


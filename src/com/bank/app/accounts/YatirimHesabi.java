package com.bank.app.accounts;

public class YatirimHesabi extends Hesap{
    String hesapTuru = "yatirim";
    public void paraEkle(double miktar)//hesaba para ekler
    {
        this.setBakiye(miktar,'+');
    }
    public void paraCek(double miktar)//hesaptan para çeker
    {
        this.setBakiye(miktar,'-');
    }
    public String getHesapTuru()//sonuç olarak hesap türünü döndürür
    {
        return hesapTuru;
    }
}

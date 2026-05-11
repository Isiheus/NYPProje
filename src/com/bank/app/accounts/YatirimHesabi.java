package com.bank.app.accounts;

public class YatirimHesabi extends Hesap{
    String hesapTuru = "yatirim";
    public void paraEkle(double miktar){
        this.setBakiye(miktar,'+');
    }
    public void paraCek(double miktar)
    {
        this.setBakiye(miktar,'-');
    }
    public String getHesapTuru() {
        return hesapTuru;
    }
}

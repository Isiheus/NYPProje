package com.bank.app.accounts;

public class YatirimHesabi extends Hesap{
    String hesapTuru = "yatirim";
    void paraEkle(double miktar){
        this.setBakiye(miktar,'+');
    }
    void paraCek(double miktar)
    {
        this.setBakiye(miktar,'-');
    }
}

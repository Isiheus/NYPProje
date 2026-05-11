package com.bank.app.accounts;

import java.util.Random;

public class Hesap {
    Random random = new Random();
    String iban;
    double bakiye;

    Hesap(){
    iban = Integer.toString(random.nextInt(900000000)+100000000);//100000000den 999999999 kadar rastgele sayı oluşturup stringe dönüştürür
    }
    public String getIban()//Sonuç olarak hesap iban ını döndürür
    {
        return iban;
    }
    public double getBakiye()
    {
        return bakiye;
    }//Sonuç olarak hesap bakiyesini döndürür
    public void setBakiye(double miktar, char islem)//Yapılan işleme ve miktarına göre hesap bakiyesini değiştirir
    {
        if(islem=='-')
        { bakiye -= miktar;}
        else if(islem=='+')
        { bakiye += miktar;}
    }
    public String getHesapTuru() //fonksiyon overridelanamazsa geçersiz hesap türü döndürür
    {
        return "Geçersiz hesap";
    }

}

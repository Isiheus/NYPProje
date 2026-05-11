package com.bank.app.accounts;

public class VadesizHesap extends Hesap{
    String hesapTuru = "vadesiz";

    public String getHesapTuru() {
        return hesapTuru;
    }



    void paraTransferi(Hesap alici, Hesap gonderen, double miktar)
    {
        if(gonderen.getBakiye()>=miktar)
        {
            gonderen.setBakiye(miktar,'-');
            alici.setBakiye(miktar,'+');
        }
    }
}


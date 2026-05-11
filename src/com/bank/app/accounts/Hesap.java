package com.bank.app.accounts;

import java.util.Random;

public class Hesap {
    Random random = new Random();
    String iban;
    double bakiye;

    Hesap(){
    iban = Integer.toString(random.nextInt(900000000)+100000000);
    }
    public String getIban(){
        return iban;
    }
    public double getBakiye()
    {
        return bakiye;
    }
    public void setBakiye(double miktar, char islem)
    {
        if(islem=='-')
        { bakiye -= miktar;}
        else if(islem=='+')
        { bakiye += miktar;}
    }

}

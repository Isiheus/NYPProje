package com.bank.app.people;

import javax.swing.text.Style;
import java.util.ArrayList;
import java.util.Random;

public class BankaPersoneli extends Kisi
{
    Random random = new Random();
    String personelId;
    ArrayList<String> musteriler = new ArrayList<>();
    public BankaPersoneli(String ad, String soyad, String email){
        super(ad,soyad,email);
        personelId = Integer.toString(random.nextInt(1000));
    }
    public String getPersonelId(){
        return personelId;
    }
}

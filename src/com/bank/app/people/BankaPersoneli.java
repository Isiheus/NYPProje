package com.bank.app.people;

import javax.swing.text.Style;
import java.util.ArrayList;
import java.util.Random;

public class BankaPersoneli extends Kisi//Kisi sınıfından miras alır
{
    Random random = new Random();
    String personelId;
    ArrayList<String> musteriler = new ArrayList<>();
    public BankaPersoneli(String ad, String soyad, String email){
        super(ad,soyad,email);//Miras aldığı Kisi sınıfının constructorını çağırır
        personelId = Integer.toString(random.nextInt(1000));//0-999 aralığında rastgele sayı oluşturup stringe dönüştürür
        System.out.println(personelId + " personel idli adı " +ad +" soyadı " + soyad +  " olan bir personel oluşturuldu" );
    }
    public String getPersonelId()//sonuç olarak personel idsini döndürür
    {
        return personelId;
    }
}

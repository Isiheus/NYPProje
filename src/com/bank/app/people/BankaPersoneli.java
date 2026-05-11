package com.bank.app.people;

import java.util.ArrayList;
import java.util.Random;

public class BankaPersoneli extends Kisi
{
    Random random = new Random();
    String personelId;
    ArrayList<String> musteriler = new ArrayList<>();
    BankaPersoneli(){
        personelId = Integer.toString(random.nextInt(1000));
    }
}

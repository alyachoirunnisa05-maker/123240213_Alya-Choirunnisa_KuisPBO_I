/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pkg123240213_kuis;

/**
 *
 * @author Lab Informatika
 */
public interface diskonOngkir {
    
    void cetakInfoDiskon(int hargaPaket)
    {

        int ongkirDasar = 0;
        if(ongkirDasar >= 30000) 
        {
            int diskon = 0;
            System.out.println("Selamat Anda mendapatkan diskon sebesar : Rp. " + hargaPaket);
            hargaPaket =  ongkirDasar - diskonOngkir;
        }
    }
}

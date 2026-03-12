/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240213_kuis;

/**
 *
 * @author Lab Informatika
 */
public class kirimSameDay extends kirimEkspres implements diskonOngkir{
    
    public kirimSameDay(String namaPaket, String ongkirDasar, int hargaPaket) throws dataKirimTidakValidException
    {
        super(namaPaket, ongkirDasar, hargaPaket);
    }

    @Override
    public int hitungTotalHarga() {
        return (ongkirDasar - diskonOngkir) + 10000;
    }
    
}

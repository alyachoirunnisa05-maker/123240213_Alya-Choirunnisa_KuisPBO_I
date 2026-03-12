/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240213_kuis;

/**
 *
 * @author Lab Informatika
 */
public class kirimEkspres extends paketKirim implements diskonOngkir{
    
    public kirimEkspres (String namaPaket, String ongkirDasar, int hargaPaket) throws dataKirimTidakValidException
    {
        super(namaPaket, ongkirDasar, hargaPaket);
    }

    @Override
    public int hitungTotalHarga() {
        String diskonOngkir;
        return (ongkirDasar - diskonOngkir) + 5000;
    }

    @Override
    public void cetakInfoDiskon(int hargaPaket) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}

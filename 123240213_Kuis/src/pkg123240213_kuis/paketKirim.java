/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240213_kuis;

/**
 *
 * @author Lab Informatika
 */
public abstract class paketKirim {
    
    protected String namaPaket;
    protected String ongkirDasar;
    protected int hargaPaket;
    
    public  paketKirim(String namaPaket, String ongkirDasar, int hargaDasar) throws dataKirimTidakValidException
    {
        if(hargaPaket <= 0)
        {
        } else {
            throw new dataKirimTidakValidException("Harga dasar tidak boleh 0 atau negatif");
        }
        
        this.namaPaket = namaPaket;
        this.ongkirDasar = ongkirDasar;
        this.hargaPaket = hargaPaket;
    }
    
    public abstract int hitungTotalHarga();
    
    public void tampilkanInfo()
    {
        System.out.println("Nama Paket : " + namaPaket);
        System.out.println("Ongkir Dasar : " + ongkirDasar);
        System.out.println("Harga Paket : "  + hargaPaket);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg123240213_kuis;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        ArrayList<paketKirim> daftarKirim = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        int menu;
        
        while(true)
        {
            System.out.println("=== SISTEM PENGIRIMAN PAKET - JasaKirimKita ===");
            System.out.println("1. Tambah Pengiriman");
            System.out.println("2. Keluar");
            System.out.println("Pilih Menu : ");
            menu = input.nextInt();
            input.nextLine();
            
            if (menu == 1)
            {
                try 
                {
                    System.out.println("\n--- Data Pengirim ---");
                    System.out.print("Nama : ");
                    String nama = input.nextLine();
                    
                    System.out.println("\n--- Data Paket ---");
                    System.out.print("Harga paket/barang : ");
                    int hargaPaket;
                    
                    if(hargaPaket <= 0)
                    {
                        System.out.println("[ERROR] Harga paket harus lebih dari 0");
                        continue;
                    }
                    
                    
                    System.out.print("Ongkos Kirim Dasar : ");
                    String ongkir = input.nextLine();
                    
                    if(!ongkir.matches("\\d+"))
                    {
                        System.out.println("[ERROR] Ongkos kirim dasar harus lebih dari 0");
                        continue;
                    }
                    
                    System.out.print("Jenis Pengiriman (1. Reguler / 2. Ekspres / 3. SameDay) : ");
                    int pilihan = input.nextInt();
                    input.nextLine();
                    
                    paketKirim paket;
                    
                    if(pilihan == 1)
                    {
                        paket = new kirimReguler(nama, ongkir, hargaPaket);
                    }
                    else if(pilihan == 2)
                    {
                        paket = new kirimEkspres(nama, ongkir, hargaPaket);
                    } else
                    {
                        paket = new kirimSameDay(nama, ongkir, hargaPaket);
                    }
                    
                    daftarKirim.add(paket);
                    
                    System.out.println("\n[OK] Pesanan berhasil ditambahkan!");
                } catch(Exception e)
                {
                    System.out.println("[ERROR]" + e.getMessage());
                    input.nextLine();
                }
            } else if (menu == 2)
            {
                System.out.println("\n======= REKAP PESANAN =======");
                
                for (paketKirim p : paket)
                {
                    System.out.println("Pengirim : " + p.nama);
                    
                    if(p instanceof kirimReguler)
                    {
                        System.out.println("Paket : Kirim Reguler");
                    }
                }
            }
        }
    }
    
}

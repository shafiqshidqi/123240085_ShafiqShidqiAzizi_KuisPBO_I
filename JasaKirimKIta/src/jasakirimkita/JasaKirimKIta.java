/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jasakirimkita;

/**
 *
 * @author Lab Informatika
 */

import java.util.ArrayList;
import java.util.Scanner;

public class JasaKirimKIta {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<PaketKiriman> daftarKiriman = new ArrayList<>();
        boolean jalan = true;
        
        //code utama
        while (jalan) {
            System.out.println("===== SISTEM PENGIRIMAN PAKET -  Jasa Kirim Kita =====");            
            System.out.println("1. Tambah pesanan \n2. Keluar\nPilih Opsi: ");
            int pilihan = input.nextInt();
            input.nextLine();
            
            switch (pilihan) {
                case 1:
                    try {
                        System.out.print("Masukkan Nama   :");
                        String nama = input.nextLine();
                        System.out.print("Harga Paket   :");
                        Integer hargaPaket = input.nextInt();
                        
                        if(hargaPaket <= 0) 
                            throw new DataKirimTidakValidException("Harga Paket Harut Lebih Dari 0!");
                        
                        Pengirim pengirim = new Pengirim(nama);
                        
                        System.out.print("Ongkir Dasar   :");
                        int ongkirDasar = input.nextInt();
                        System.out.print("Jenis Pengiriman (1. Regular / 2. Ekspres / 3. SameDay):");
                        int jenis = input.nextInt();
                        
                        PaketKiriman kiriman;
                        if (jenis == 1) kiriman = new KirimReguler(hargaPaket, ongkirDasar, pengirim);
                        else if (jenis == 2) kiriman = new KirimEkspres(hargaPaket, ongkirDasar, pengirim);
                        else if(jenis == 3) kiriman = new KirimSameDay(hargaPaket, ongkirDasar, pengirim);
                        else {
                            System.out.println("Jenis tidak valid");
                            break;
                        }
                        
                        daftarKiriman.add(kiriman);
                        
                        System.out.println("Data Berhasil Diinput");
                        
                    }catch (DataKirimTidakValidException e){
                        System.out.println("[ERROR}" + e.getMessage());
                    }break;
                    
                case 2:
                    jalan = false;
                    
                    for (PaketKiriman p : daftarKiriman){
                        //System.out.println("Pengirim          :" + p.getPengirim().getNama());
                        System.out.println("Jenis Pengiriman  :" + p.getNamaPaket());
                        System.out.println("Total Ongkir      : Rp. " + p.getOngkirDasar());
                        
//                        if (p instanceof DiskonOngkir)((DiskonOngkir()p).cetakInfoDiskon(p.getHargaPaket());
//                        else System.out.println("Diskon Ongkir   : TIdak memenuhi syarat diskon");
                    }
                    break;
            }
        }
        input.close();
    }
    
}

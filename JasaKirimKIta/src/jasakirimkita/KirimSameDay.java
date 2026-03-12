/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasakirimkita;

/**
 *
 * @author Lab Informatika
 */
public class KirimSameDay extends PaketKiriman implements DiskonOngkir{
    public KirimSameDay(int hargaPaket, int ongkirDasar, Pengirim pengirim) throws DataKirimTidakValidException{
        super("Kirim Same Day", ongkirDasar, hargaPaket);
    }

    @Override
    public int hitungTotalHarga() {
//        int totalHarga = ongkirDasar-d
        return hitungTotalHarga();
        }

    @Override
    public void cetakInfoDiskon(int hargaPaket) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
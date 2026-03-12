/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasakirimkita;

/**
 *
 * @author Lab Informatika
 */
public class KirimReguler extends PaketKiriman implements DiskonOngkir{
    public KirimReguler(int hargaPaket, int ongkirDasar, Pengirim pengirim) throws DataKirimTidakValidException{
        super("Kirim Reguler", ongkirDasar, hargaPaket);
    }

    @Override
    public int hitungTotalHarga() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void cetakInfoDiskon(int hargaPaket) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}

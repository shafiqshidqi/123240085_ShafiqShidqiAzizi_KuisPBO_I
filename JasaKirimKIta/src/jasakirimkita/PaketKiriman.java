/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasakirimkita;

/**
 *
 * @author Lab Informatika
 */
public abstract class PaketKiriman {
    protected String namaPaket;
    protected int ongkirDasar;
    protected int hargaPaket;
    protected Pengirim pengirim;
    
    public PaketKiriman(String namaPaket, int ongkirDasar, int hargaPaket){
        this.namaPaket = namaPaket;
        this.ongkirDasar = ongkirDasar;
        this.hargaPaket = hargaPaket;
        this.pengirim = pengirim;
    }
    
    //getter dan method
    public String getNamaPaket(){
        return  namaPaket;
    }
    public int getOngkirDasar(){
        return ongkirDasar;
    }
    public int getHargaPaket(){
        return hargaPaket;
    }
    public Pengirim getPengirim(){
        return pengirim;
    }
    
    public abstract int hitungTotalHarga();
    
}

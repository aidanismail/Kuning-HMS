/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ruri
 */
public class Medicine {
    private int idObat;
    private String nama;
    private String tglProduksi;   // Use LocalDate if preferred
    private String tglKadaluarsa; // Use LocalDate if preferred
    private String jenis;
    private double harga;
    private int stok;

    // Constructor
    public Medicine() {
        this.idObat = 0;
        this.nama = "";
        this.tglProduksi = "";
        this.tglKadaluarsa = "";
        this.jenis = "";
        this.harga = 0;
        this.stok = 0;
    }
    
    public Medicine(int idObat, String nama, String tglProduksi, String tglKadaluarsa, 
                String jenis, double harga, int stok) {
        this.idObat = idObat;
        this.nama = nama;
        this.tglProduksi = tglProduksi;
        this.tglKadaluarsa = tglKadaluarsa;
        this.jenis = jenis;
        this.harga = harga;
        this.stok = stok;
    }

    public int getIdObat() {
        return idObat;
    }

    public void setIdObat(int idObat) {
        this.idObat = idObat;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getTglProduksi() {
        return tglProduksi;
    }

    public void setTglProduksi(String tglProduksi) {
        this.tglProduksi = tglProduksi;
    }

    public String getTglKadaluarsa() {
        return tglKadaluarsa;
    }

    public void setTglKadaluarsa(String tglKadaluarsa) {
        this.tglKadaluarsa = tglKadaluarsa;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    @Override
    public String toString() {
        return "Medicine{" + "idObat=" + idObat + ", nama=" + nama + ", tglProduksi=" + tglProduksi + ", tglKadaluarsa=" + tglKadaluarsa + ", jenis=" + jenis + ", harga=" + harga + ", stok=" + stok + '}';
    }

    void setVisible(boolean b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}

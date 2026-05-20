package Ss13Rikke.Gioi1;

public class Invoice {
    private String maHD;
    private Double soTien;

    public Invoice(String maHD, Double soTien) {
        this.maHD = maHD;
        this.soTien = soTien;
    }

    public String getMaHD() {
        return maHD;
    }

    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

    public Double getSoTien() {
        return soTien;
    }

    public void setSoTien(Double soTien) {
        this.soTien = soTien;
    }

    @Override
    public String toString() {
        return ("Mã HD:"+ maHD + "| Số tiền:"+soTien);
    }
}

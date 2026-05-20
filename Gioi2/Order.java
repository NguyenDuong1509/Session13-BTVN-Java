package Ss13Rikke.Gioi2;

public class Order {
    private String maDH;
    private String nameKH;

    public Order(String maDH, String nameKH) {
        this.maDH = maDH;
        this.nameKH = nameKH;
    }

    public String getMaDH() {
        return maDH;
    }

    public void setMaDH(String maDH) {
        this.maDH = maDH;
    }

    public String getNameKH() {
        return nameKH;
    }

    public void setNameKH(String nameKH) {
        this.nameKH = nameKH;
    }

    @Override
    public String toString() {
        return "Mã Đơn Hàng: "+maDH +"Tên khách hàng: "+nameKH;
    }
}

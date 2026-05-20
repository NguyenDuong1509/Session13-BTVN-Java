package Ss13Rikke.Gioi1;

import java.util.ArrayList;

public class InvoiceManager implements Manage<Invoice> {
    private ArrayList<Invoice> billList;

    public InvoiceManager(ArrayList<Invoice> billList) {
        this.billList = billList;
    }

    @Override
    public void add(Invoice item) {
        billList.add(new Invoice(item.getMaHD(), item.getSoTien()));
        System.out.println("Thêm hóa đơn mới thành công!");
    }

    @Override
    public void update(int index, Invoice item) {
        if(index >= 0 && index < billList.size()) {
            billList.set(index, item);
            System.out.println("Cập nhật thành công");
        } else {
            System.out.println("Vị trí index không đúng");
        }
    }

    @Override
    public void delete(int index) {
        if(index >= 0 && index < billList.size()) {
           Invoice removed = billList.remove(index);
            System.out.println("Đã xóa hóa đơn"+removed.getMaHD());
        } else {
            System.out.println("Vị trí index không đúng");
        }
    }
    @Override
    public void display() {
        if(billList.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        int i = 0;
        for(Invoice invoices : billList) {
            System.out.println("Số Index:" + i +"]"+"| Mã hóa đơn:" + invoices.getMaHD() + "| Số tiền:"+ invoices.getSoTien());
            i++;
        }
    }
    public int getSize() {
        return billList.size();
    }
}

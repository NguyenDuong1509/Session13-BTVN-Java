package Ss13Rikke.Gioi1;

import Ss13Rikke.Kha2.Student;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Invoice> list = new ArrayList<>();
        InvoiceManager manager = new InvoiceManager(list);

        Scanner sc = new Scanner(System.in);
        int chon;
        do {
            System.out.println("""
                    ========================MENU QUẢN LÝ HÓA ĐƠN========================
                    1.Thêm hóa đơn
                    2.Sửa hóa đơn
                    3.Xóa hóa đơn
                    4.Hiển thị danh sách hóa đơn
                    5.Thoát
                    """);
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                    System.out.println("Thêm hóa đơn mới");
                    System.out.println("Nhập mã hóa đơn: ");
                    String maHD = sc.nextLine();
                    System.out.println("Nhập số tiền: ");
                    Double soTien = Double.parseDouble(sc.nextLine());

                    Invoice newInvoice = new Invoice(maHD, soTien);
                    manager.add(newInvoice);
                    break;
                case 2:
                    manager.display();
                    if(manager.getSize() == 0)
                        break;
                    System.out.println("Nhập chỉ số Index cần sửa: ");
                    int editIndex = Integer.parseInt(sc.nextLine());
                    System.out.println("Nhập mã hóa đơn mới: ");
                    String maMoi = sc .nextLine();
                    System.out.println("Nhập số tiền mới: ");
                    Double tienMoi = Double.parseDouble(sc.nextLine());

                    Invoice updateInvoice = new Invoice(maMoi, tienMoi);
                    manager.update(editIndex,updateInvoice);
                    break;
                case 3:
                    System.out.println("--- Xóa hóa đơn ---");
                    manager.display();
                    if (manager.getSize() == 0) break;
                    System.out.println("Nhập số Index cần xóa");
                    int deleteIndex = Integer.parseInt(sc.nextLine());
                    manager.delete(deleteIndex);
                    break;
                case 4:
                    manager.display();
                    break;
                case 5:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Vui lòng nhập đúng định dạng từ 1->5");
                    break;
            }
        }while (chon!=5);
    }
}

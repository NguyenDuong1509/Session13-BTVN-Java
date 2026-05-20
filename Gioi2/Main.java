package Ss13Rikke.Gioi2;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Order> list =  new ArrayList<>();
        OrderManager manager = new OrderManager(list);

        Scanner sc = new Scanner(System.in);
        int chon;
        do {
            System.out.println("""
                    ================MENU QUẢN LÝ ĐƠN HÀNG=============
                    1.Thêm đơn hàng
                    2.Sửa đơn hàng
                    3.Xóa đơn hàng
                    4.Hiển thị danh sách các đơn hàng
                    5.Thoát
                    """);
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                    System.out.println("Nhập mã đơn hàng: ");
                    String maDH = sc.nextLine();
                    System.out.println("Nhập tên khách hàng: ");
                    String maKH = sc.nextLine();

                    Order neworder = new Order(maDH,maKH);
                    manager.add(neworder);
                    break;
                case 2:
                    manager.display();
                    if(manager.getProductList().isEmpty()){
                        break;
                    } else {
                        System.out.println("Nhâp chỉ số Index cần sửa: ");
                        int indexEdit = Integer.parseInt(sc.nextLine());

                        System.out.println("Nhập mã đơn hàng mới: ");
                        String newDH = sc.nextLine();
                        System.out.println("Nhập tên khách hàng mới: ");
                        String newKH = sc.nextLine();

                        Order updateOrder = new Order(newDH,newKH);
                        manager.update(indexEdit,updateOrder);
                    }
                    break;
                case 3:
                    manager.display();
                    if (manager.getProductList().isEmpty()) {
                        break;
                    } else {
                        System.out.println("Nhập số Index cần xóa:");
                        int deleteIndex = Integer.parseInt(sc.nextLine());
                        manager.delete(deleteIndex);
                    }

                    break;
                case 4:
                    manager.display();
                    break;
                case 5:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println( "Vui lòng nhập đúng định dạng(1-5)!");
                    break;
            }
        }while (chon!=5);
    }
}

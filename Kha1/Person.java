package Ss13Rikke.Kha1;

import java.util.LinkedList;
import java.util.Scanner;

public class Person {
    String name;
    String email;
    int phone;

    public Person(String name, String email, int phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Person> danhsachND = new LinkedList<>();
        int chon;
        do {
            System.out.println("""
                    ====================MENU QUẢN LÝ NGƯỜI DÙNG=================
                    1.Thêm người dùng
                    2.Xóa người dùng
                    3.Hiển thị danh sách người dùng
                    4.Thoát
                    """);
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                    System.out.println("Nhập tên người dùng: ");
                    String name =  sc.nextLine();
                    System.out.println("Nhập email: ");
                    String email = sc.nextLine();
                    System.out.println("Số điện thoại: ");
                    int phone = Integer.parseInt(sc.nextLine());

                    danhsachND.add(new Person(name,email,phone));
                    System.out.println("Thêm người dùng thành công");

                    break;
                case 2:
                    if(danhsachND.isEmpty()) {
                        System.out.println("Danh sách trống!");
                    }
                    System.out.println("Nhập email cần xóa: ");
                    String emailXoa = sc.nextLine();

                    boolean found = false;

                    for(Person p : danhsachND) {
                        if(p.email == emailXoa) {
                            danhsachND.remove(p);
                            found = true;
                        }
                    }
                    if(!found) {
                        System.out.println("Không tìm thấy email");
                    }
                    break;
                case 3:
                    if(danhsachND.isEmpty()){
                        System.out.println("Danh sách trống!");
                    }
                    System.out.println("===========Hiển thị danh sách người dùng==========");
                    for(Person s : danhsachND) {
                        System.out.println("Name:" + s.name + "| Email:"+ s.email +"| Phone:"+s.phone);
                    }
                    break;
                case 4:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Vui lòng chọn đúng định dạng");
                    break;
            }

        }while (true);
    }
}

package Ss13Rikke.Kha2;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        AttendanceManager manager = new AttendanceManager(list);

        Scanner sc = new Scanner(System.in);
        int chon;
        do {
            System.out.println("""
                    =============MENU QUẢN LÝ ĐIỂM DANH===============
                    1.Thêm sinh viên
                    2.Sửa sinh viên
                    3.Xóa sinh viên
                    4.Hiển thị danh sách sinh viên
                    5.Thoát
                    """);
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                System.out.println("Nhập tên nhân sự mới: ");
                String name = sc.nextLine();
                manager.add(new Student(name));
                break;

                case 2:
                    manager.display();
                    if(manager.getSize() == 0)
                        break;
                        System.out.println("Nhập chỉ số Index cần sửa: ");
                        int editIndex = Integer.parseInt(sc.nextLine());
                        System.out.println("Nhập tên nhân viên mới: ");
                        String newName = sc .nextLine();
                manager.update(editIndex,new Student(newName));
                    break;

                case 3:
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
                    System.out.println("Vui lòng nhập đúng định dạng");
                    break;
            }
        } while (chon != 5);
    }
}

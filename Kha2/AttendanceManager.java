package Ss13Rikke.Kha2;

import java.util.ArrayList;

public class AttendanceManager implements Manage<Student> {
    private ArrayList<Student> studentList;
    public AttendanceManager(ArrayList<Student> studentList) {

        this.studentList = studentList;
    }

    @Override
    public void add(Student item) {
        studentList.add(new Student(item.getName()));
        System.out.println("Thêm sinh viên thành công");
    }

    @Override
    public void update(int index, Student item) {
        if (index >= 0 && index < studentList.size()) {
            studentList.set(index, item);
            System.out.println("=> Cập nhật thông tin thành công!");
        } else {
            System.out.println("=> Vị trí (Index) không hợp lệ!");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < studentList.size()) {
            Student removed = studentList.remove(index);
            System.out.println("=> Đã xóa sinh viên: " + removed.getName());
        } else {
            System.out.println("=> Vị trí (Index) không hợp lệ!");
        }
    }

    @Override
    public void display() {
        if(studentList.isEmpty()) {
            System.out.println("Danh sách sinh viên trống!");
            return;
        }
        System.out.println("==============Danh sách điểm danh sinh viên=============");
        int i = 0;
        for(Student s : studentList) {
            System.out.println("[" + i + "]  Tên SV: " + s.getName());
            i++;
        }
    }
    public int getSize() {
        return studentList.size();
    }
}



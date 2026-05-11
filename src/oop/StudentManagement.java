package oop;

import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        //--Syntax: ClassName objectName = new Constructor
        //1. Khởi tạo đối tượng sinh viên 1 mà không khởi tạo bất cứ thông tin gì
        Student student1 = new Student();
        //2. Khởi tạo đối tượng sinh viên 2 và khởi tạo mã sinh viên và tên sinh viên
        Student student2 = new Student("SV002", "Nguyễn Văn B");
        //3. Khởi tạo đối tượng sinh viên 3 và khởi tạo tất cả thông tin sinh viên
        Student student3 = new Student("SV003", "Nguyễn Văn C", 20, false, "HCM", true);
        //4. Khởi tạo đối tượng sinh viên 4 và khởi tạo mã, tên, tuổi
        Student student4 = new Student("SV004", "Nguyễn Văn D", 22);
        //5. Nhập thông tin cho sinh viên 1
        Scanner scanner = new Scanner(System.in);
        System.out.println("***********NHẬP THÔNG TIN SINH VIÊN 1**********");
        student1.inputData(scanner);
        //6. Nhập thông tin cho sinh viên 2: tuổi, địa chỉ, giới tính, trạng thái
        //- Sử dụng phương thức setter
        System.out.println("***********NHẬP THÔNG TIN SINH VIÊN 2**********");
        System.out.println("Nhập vào tuổi sinh viên 2:");
        student2.setAge(Integer.parseInt(scanner.nextLine()));
        System.out.println("Nhập vào địa chỉ sinh viên 2:");
        student2.setAddress(scanner.nextLine());
        System.out.println("Nhập vào giới tính sinh viên 2:");
        student2.setSex(Boolean.parseBoolean(scanner.nextLine()));
        System.out.println("Nhập vào trạng thái sinh viên 2:");
        student2.setStatus(Boolean.parseBoolean(scanner.nextLine()));
        //7. Tính tuổi trung bình của 3 sinh viên 1,2,3
        //-- Sử dụng phương thức getter lấy giá trị tuổi của 3 sinh viên
        int avgAge = (student1.getAge() + student2.getAge() + student3.getAge())/3;

        //Truy cập vào phương thức của đối tượng: objectName.methodName(args)
        System.out.println("***********THÔNG TIN SINH VIÊN 1***************");
        student1.displayData();
        System.out.println("***********THÔNG TIN SINH VIÊN 2***************");
        student2.displayData();
        System.out.println("***********THÔNG TIN SINH VIÊN 3***************");
        student3.displayData();
        System.out.println("***********THÔNG TIN SINH VIÊN 4***************");
        student4.displayData();
    }
}

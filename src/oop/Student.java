package oop;

import java.util.Scanner;

public class Student {
    /*
     * Xây dựng lớp sinh viên để quản lý các thông tin sau:
     * - Đặc điểm: mã, tên, tuổi, giới tính, địa chỉ, trạng thái
     * - Hàm tạo:
     *       + khởi tạo đối tượng mà không khởi tạo bất cứ thông tin gì của đối tượng
     *       + Khởi tạo đối tượng và khởi tạo thông tin mã và tên sinh viên
     *       + khởi tạo đối tượng và khởi tạo tất cả thông tin sinh viên
     * - Các hành vi của sinh viên:
     *       + Tính tổng 2 số nguyên
     *       + Xin chào giảng viên
     *       + Cho phép nhập thông tin sinh viên
     *       + Cho phép hiển thị thông tin sinh viên
     * */
    //1. Fields | Properties | Attributes: Mô tả đặc điểm của đối tượng
    //-- Syntax: private + datatype + attName;
    //Bổ từ truy cập private đảm bảo tính bao đóng của OOP
    private String studentId;
    private String studentName;
    private int age;
    private boolean sex;
    private String address;
    private boolean status;

    //2. Constructors: Khởi tạo đối tượng từ lớp
    //-- Default Constructor: Không tham số
    public Student() {
    }

    //-- Constructor 2 tham số: khởi tạo mã sinh viên và tên sinh viên
    public Student(String studentId, String studentName) {
        //this: đại diện cho đối tượng đang làm việc
        this.studentId = studentId;
        this.studentName = studentName;
    }

    //-- Constructor đầy đủ tham số: Khởi tạo tất cả thông tin của sinh viên
    public Student(String studentId, String studentName, int age, boolean sex, String address, boolean status) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.sex = sex;
        this.address = address;
        this.status = status;
    }

    public Student(String studentId, String studentName, int age) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
    }

    //3. Methods: Mô tả hành vi của đối tượng
    //-- Syntax: Access Modifier + Return Datatype + methodName(params)
    //-- Param: Datatype + paramName
    //3.1. Getter/Setter: public API cho phép truy cập các thuộc tính từ bên ngoài
    //---- Getter: lấy dữ liệu các thuộc tính
    //---- Setter: gán giá trị cho các thuộc tính
    public String getStudentId() {
//        if (studentId.equals("SV001") || studentId.equals("SV002")) {
//            return studentId;
//        }
//        return null;
        return studentId;
    }

    public void setStudentId(String studentId) {
//        if (studentId.equals("SV001") || studentId.equals("SV002")) {
//            this.studentId = studentId;
//        }
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isSex() {
        return sex;
    }

    public void setSex(boolean sex) {
        this.sex = sex;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    //3.2. Behavior methods: Thể hiện hành vi của đối tượng
    //-- Phương thức có nhiều tham số
    public int addNumbers(int firstNumber, int secondNumber) {
        return firstNumber + secondNumber;
        //return: kết thúc phương thức và trả về nơi gọi nó
    }

    //- Phương thức có 1 tham số
    protected void helloTeacher(String teacherName) {
        System.out.println("Hello " + teacherName);
    }

    public void inputData(Scanner scanner) {
        System.out.println("Nhập vào mã sinh viên:");
        this.studentId = scanner.nextLine();
        System.out.println("Nhập vào tên sinh viên:");
        this.studentName = scanner.nextLine();
        System.out.println("Nhập vào tuổi sinh viên:");
        this.age = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhập vào địa chỉ sinh viên:");
        this.address = scanner.nextLine();
        System.out.println("Nhập vào giới tính sinh viên:");
        this.sex = Boolean.parseBoolean(scanner.nextLine());
        System.out.println("Nhập vào trạng thái sinh viên:");
        this.status = Boolean.parseBoolean(scanner.nextLine());
    }

    //-- Phương thức không có tham số
    public void displayData() {
        System.out.printf("Mã SV: %s - Tên SV: %s - Tuổi: %d - Giới tính: %s\n",
                this.studentId, this.studentName, this.age, this.sex ? "Nam" : "Nữ");
        System.out.printf("Địa chỉ: %s - Trạng thái: %b\n",
                this.address, this.status);
    }
}

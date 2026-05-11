package oop;

import java.util.Scanner;

public class BookManagement {
    /*
     * 1. Khai báo 1 mảng gồm 3 sách
     * 2. In menu và thực hiện các chức năng theo menu
     * ***********MENU************
     * 1. Nhập thông tin các sách
     * 2. Hiển thị thông tin các sách
     * 3. Tính lợi nhuận các sách
     * 4. Sắp xếp sách theo lợi nhuận giảm dần
     * 5. Tìm kiếm sách theo tên sách (gần đúng)
     * 6. Thoát
     * */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Book[] books = new Book[3];
        do {
            System.out.println("************MENU****************");
            System.out.println("1. Nhập thông tin sách");
            System.out.println("2. Hiển thị thông tin sách");
            System.out.println("3. Tính lợi nhuận sách");
            System.out.println("4. Sắp xếp sách theo lợi nhuận giảm dần");
            System.out.println("5. Tìm kiếm sách theo tên sách");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    for (int i = 0; i < books.length; i++) {
                        //Khởi tạo đối tượng sách cho từng phần tử
                        books[i] = new Book();
                        //Nhập thông tin sách
                        books[i].inputData(scanner);
                    }
                    break;
                case 2:
                    for (int i = 0; i < books.length; i++) {
                        if (books[i] != null) {
                            books[i].displayData();
                        }
                    }
                    break;
                case 3:
                    for (int i = 0; i < books.length; i++) {
                        books[i].calProfit();
                    }
                    System.out.println("Đã tính xong tất cả lợi nhuận cho các sách");
                    break;
                case 4:
                    for (int i = 0; i < books.length - 1; i++) {
                        for (int j = i + 1; j < books.length; j++) {
                            if (books[i].getProfit() < books[j].getProfit()) {
                                Book temp = books[i];
                                books[i] = books[j];
                                books[j] = temp;
                            }
                        }
                    }
                    System.out.println("Đã sắp xếp xong các sách theo lợi nhuận giảm dần");
                    break;
                case 5:
                    int cntBook = 0;
                    System.out.println("Nhập vào tên sách cần tìm:");
                    String searchName = scanner.nextLine();
                    System.out.println("Các sách tìm thấy là:");
                    for (int i = 0; i < books.length; i++) {
                        if (books[i].getBookName().toLowerCase().contains(searchName.toLowerCase())) {
                            books[i].displayData();
                            cntBook++;
                        }
                    }
                    System.out.printf("Tìm thấy %d sách thỏa mãn điều kiện\n", cntBook);
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng nhập từ 1-6");
            }
        } while (true);
    }
}

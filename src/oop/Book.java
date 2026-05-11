package oop;

import java.util.Scanner;

public class Book {
    /*
     * Xây dựng lớp Book gồm các thành phần sau:
     * 1. Các thuộc tính: mã sách, tên sách, giá nhập, giá xuất, lợi nhuận, tác giả, trạng thái
     * 2. Các constructor:
     *   - Default Constructor - 0 tham số
     *   - Constructor đầy đủ tham số
     * 3. Các phương thức
     *   - Getter/setter
     *   - Các phương thức hành vi:
     *       + Nhập thông tin sách (trừ lợi nhuận)
     *       + Hiển thị thông tin sách
     *       + Tính lợi nhuận sách: lợi nhuận = giá xuất - giá nhập
     * */
    private String bookId;
    private String bookName;
    private float importPrice;
    private float exportPrice;
    private float profit;
    private String author;
    private boolean status;

    public Book() {
    }

    public Book(String bookId, String bookName, float importPrice, float exportPrice, float profit, String author, boolean status) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.importPrice = importPrice;
        this.exportPrice = exportPrice;
        this.profit = profit;
        this.author = author;
        this.status = status;
    }

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public float getImportPrice() {
        return importPrice;
    }

    public void setImportPrice(float importPrice) {
        this.importPrice = importPrice;
    }

    public float getExportPrice() {
        return exportPrice;
    }

    public void setExportPrice(float exportPrice) {
        this.exportPrice = exportPrice;
    }

    public float getProfit() {
        return profit;
    }

    public void setProfit(float profit) {
        this.profit = profit;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void inputData(Scanner scanner) {
        System.out.println("Nhập vào mã sách:");
        this.bookId = scanner.nextLine();
        System.out.println("Nhập vào tên sách:");
        this.bookName = scanner.nextLine();
        System.out.println("Nhập vào giá nhập của sách:");
        this.importPrice = Float.parseFloat(scanner.nextLine());
        System.out.println("Nhập vào giá xuất của sách:");
        this.exportPrice = Float.parseFloat(scanner.nextLine());
        System.out.println("Nhập vào tác giả sách:");
        this.author = scanner.nextLine();
        System.out.println("Nhập vào trạng thái sách:");
        this.status = Boolean.parseBoolean(scanner.nextLine());
    }

    public void displayData() {
        System.out.printf("Mã sách: %s - Tên sách: %s - Tác giả: %s - Trạng thái: %s\n",
                this.bookId, this.bookName, this.author, this.status ? "Đang bán" : "Hết hàng");
        System.out.printf("Giá nhập: %.1f - Giá xuất: %.1f - Lợi nhuận: %.1f\n",
                this.importPrice, this.exportPrice, this.profit);
    }

    public void calProfit() {
        this.profit = this.exportPrice - this.importPrice;
    }
}

package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookManager manager = new BookManager();
        Scanner scanner = new Scanner(System.in, "UTF-8");

        while (true) {
            System.out.println("\n=== HE THONG QUAN LY THU VIEN ===");
            System.out.println("1. Them sach moi");
            System.out.println("2. Cap nhat thong tin sach");
            System.out.println("3. Xoa sach khoi thu vien");
            System.out.println("4. Tim kiem sach theo tac gia");
            System.out.println("5. Hien thi toan bo sach");
            System.out.println("6. Thoat chuong trinh");
            System.out.print("Moi ban chon chuc nang (1-6): ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Dinh dang khong hop le! Vui long nhap ky so tu 1 den 6.");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Nhap tieu de sach (Bat buoc): ");
                        String title = scanner.nextLine().trim();
                        if (title.isEmpty()) {
                            throw new IllegalArgumentException("Tieu de sach khong duoc de trong!");
                        }

                        System.out.print("Nhap ten tac gia (Bat buoc): ");
                        String author = scanner.nextLine().trim();
                        if (author.isEmpty()) {
                            throw new IllegalArgumentException("Ten tac gia khong duoc de trong!");
                        }

                        System.out.print("Nhap nam xuat ban: ");
                        int year;
                        try {
                            year = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Nam xuat ban phai la so nguyen!");
                        }

                        System.out.print("Nhap gia ban: ");
                        double price;
                        try {
                            price = Double.parseDouble(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Gia ban phai la chuoi so hop le!");
                        }

                        Book newBook = new Book(title, author, year, price);
                        manager.addBook(newBook);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu dau vao sai: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Nhap ma ID quyen sach can sua: ");
                        int id;
                        try {
                            id = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("ID sach phai la mot so nguyen!");
                        }

                        System.out.print("Nhap tieu de moi (Bat buoc): ");
                        String title = scanner.nextLine().trim();
                        if (title.isEmpty()) {
                            throw new IllegalArgumentException("Tieu de sach khong duoc de trong!");
                        }

                        System.out.print("Nhap ten tac gia moi (Bat buoc): ");
                        String author = scanner.nextLine().trim();
                        if (author.isEmpty()) {
                            throw new IllegalArgumentException("Ten tac gia khong duoc de trong!");
                        }

                        System.out.print("Nhap nam xuat ban moi: ");
                        int year;
                        try {
                            year = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Nam xuat ban phai la so nguyen!");
                        }

                        System.out.print("Nhap gia ban moi: ");
                        double price;
                        try {
                            price = Double.parseDouble(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Gia ban phai la chuoi so hop le!");
                        }

                        Book updatedBook = new Book(title, author, year, price);
                        manager.updateBook(id, updatedBook);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu dau vao sai: " + e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Nhap ma ID sach can xoa: ");
                        int id;
                        try {
                            id = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("ID phai la mot so nguyen!");
                        }

                        manager.deleteBook(id);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu dau vao sai: " + e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        System.out.print("Nhap ten tac gia can tim kiem: ");
                        String author = scanner.nextLine().trim();
                        if (author.isEmpty()) {
                            throw new IllegalArgumentException("Tu khoa tim kiem khong duoc de trong!");
                        }

                        manager.findBooksByAuthor(author);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu dau vao sai: " + e.getMessage());
                    }
                    break;

                case 5:
                    manager.listAllBooks();
                    break;

                case 6:
                    System.out.println("Dang dong ung dung quan ly thu vien. Tam biet!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Chuc nang khong hop le. Vui long chon tu 1 den 6.");
            }
        }
    }
}

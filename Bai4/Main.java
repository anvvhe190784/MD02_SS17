package org.example;

import java.sql.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        OrderManager manager = new OrderManager();
        Scanner scanner = new Scanner(System.in, "UTF-8");

        while (true) {
            System.out.println("\n=== HE THONG QUAN LY CUA HANG ===");
            System.out.println("1. Them san pham moi");
            System.out.println("2. Cap nhat thong tin khach hang");
            System.out.println("3. Them khach hang moi");
            System.out.println("4. Tao don hang moi");
            System.out.println("5. Hien thi toan bo don hang");
            System.out.println("6. Tim kiem don hang theo khach hang");
            System.out.println("7. Thoat chuong trinh");
            System.out.print("Mời ban chon chuc nang (1-7): ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Dinh dang khong hop le! Vui long nhap so tu 1 den 7.");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Nhap ten san pham (Bat buoc): ");
                        String name = scanner.nextLine().trim();
                        if (name.isEmpty()) {
                            throw new IllegalArgumentException("Ten san pham khong duoc de trong!");
                        }

                        System.out.print("Nhap gia san pham: ");
                        double price;
                        try {
                            price = Double.parseDouble(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Gia san pham phai la mot chuoi so hop le!");
                        }

                        Product product = new Product(name, price);
                        manager.addProduct(product);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu dau vao sai: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Nhap ma khach hang can sua: ");
                        int customerId;
                        try {
                            customerId = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Ma khach hang phai la so nguyen!");
                        }

                        System.out.print("Nhap ten moi (Bat buoc): ");
                        String name = scanner.nextLine().trim();
                        if (name.isEmpty()) {
                            throw new IllegalArgumentException("Ten khach hang khong duoc de trong!");
                        }

                        System.out.print("Nhap email moi (Bat buoc): ");
                        String email = scanner.nextLine().trim();
                        if (email.isEmpty()) {
                            throw new IllegalArgumentException("Email khong duoc de trong!");
                        }

                        Customer customer = new Customer(name, email);
                        manager.updateCustomer(customerId, customer);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu dau vao sai: " + e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Nhap ten khach hang (Bat buoc): ");
                        String name = scanner.nextLine().trim();
                        if (name.isEmpty()) {
                            throw new IllegalArgumentException("Ten khach hang khong duoc de trong!");
                        }

                        System.out.print("Nhap email (Bat buoc): ");
                        String email = scanner.nextLine().trim();
                        if (email.isEmpty()) {
                            throw new IllegalArgumentException("Email khong duoc de trong!");
                        }

                        Customer customer = new Customer(name, email);
                        manager.addCustomer(customer);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu dau vao sai: " + e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        System.out.print("Nhap ma khach hang: ");
                        int customerId;
                        try {
                            customerId = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Ma khach hang phai la so nguyen!");
                        }

                        System.out.print("Nhap ma san pham muon mua: ");
                        int productId;
                        try {
                            productId = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Ma san pham phai la so nguyen!");
                        }

                        Product product = manager.getProductById(productId);
                        if (product == null) {
                            throw new IllegalArgumentException("San pham khong ton tai!");
                        }

                        System.out.print("Nhap so luong mua: ");
                        int quantity;
                        try {
                            quantity = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("So luong mua phai la so nguyen!");
                        }
                        if (quantity <= 0) {
                            throw new IllegalArgumentException("So luong mua phai lon hon 0!");
                        }

                        double totalAmount = product.getPrice() * quantity;
                        Date orderDate = new Date(System.currentTimeMillis());

                        Order order = new Order(customerId, orderDate, totalAmount);
                        manager.createOrder(order);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu dau vao sai: " + e.getMessage());
                    }
                    break;

                case 5:
                    manager.listAllOrders();
                    break;

                case 6:
                    try {
                        System.out.print("Nhap ma khach hang de tim kiem: ");
                        int customerId;
                        try {
                            customerId = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Ma khach hang phai la so nguyen!");
                        }

                        manager.getOrdersByCustomer(customerId);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu dau vao sai: " + e.getMessage());
                    }
                    break;

                case 7:
                    System.out.println("Dang dong ung dung. Tam biet!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Chuc nang khong ton tai. Vui long chon tu 1 den 7.");
            }
        }
    }
}
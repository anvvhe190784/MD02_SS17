package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManagement manager = new TaskManagement();
        Scanner scanner = new Scanner(System.in, "UTF-8");

        while (true) {
            System.out.println("\n=== HE THONG QUAN LY TO-DO LIST ===");
            System.out.println("1. Them cong viec moi");
            System.out.println("2. Hien thi danh sach cong viec");
            System.out.println("3. Cap nhat trang thai cong viec");
            System.out.println("4. Xoa cong viec");
            System.out.println("5. Tim kiem cong viec theo ten");
            System.out.println("6. Thong ke cong viec");
            System.out.println("7. Thoat chuong trinh");
            System.out.print("Moi ban chon chuc nang (1-7): ");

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
                        System.out.print("Nhap ten cong viec (Bat buoc): ");
                        String taskName = scanner.nextLine().trim();
                        if (taskName.isEmpty()) {
                            throw new IllegalArgumentException("Ten cong viec khong duoc de trong!");
                        }

                        System.out.print("Nhap trang thai (1: Chua hoan thanh / 2: Da hoan thanh): ");
                        String statusChoice = scanner.nextLine().trim();
                        String status;
                        if ("1".equals(statusChoice)) {
                            status = "Chua hoan thanh";
                        } else if ("2".equals(statusChoice)) {
                            status = "Da hoan thanh";
                        } else {
                            throw new IllegalArgumentException("Lua chon trang thai khong hop le!");
                        }

                        manager.addTask(taskName, status);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu nhap sai: " + e.getMessage());
                    }
                    break;

                case 2:
                    manager.listTasks();
                    break;

                case 3:
                    try {
                        System.out.print("Nhap ID cong viec can cap nhat: ");
                        int taskId;
                        try {
                            taskId = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("ID phai la mot so nguyen!");
                        }

                        System.out.print("Nhap trang thai moi (1: Chua hoan thanh / 2: Da hoan thanh): ");
                        String statusChoice = scanner.nextLine().trim();
                        String status;
                        if ("1".equals(statusChoice)) {
                            status = "Chua hoan thanh";
                        } else if ("2".equals(statusChoice)) {
                            status = "Da hoan thanh";
                        } else {
                            throw new IllegalArgumentException("Lua chon trang thai khong hop le!");
                        }

                        manager.updateTaskStatus(taskId, status);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu nhap sai: " + e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        System.out.print("Nhap ID cong viec can xoa: ");
                        int taskId;
                        try {
                            taskId = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("ID phai la mot so nguyen!");
                        }

                        manager.deleteTask(taskId);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu nhap sai: " + e.getMessage());
                    }
                    break;

                case 5:
                    try {
                        System.out.print("Nhap ten cong viec can tim: ");
                        String searchName = scanner.nextLine().trim();
                        if (searchName.isEmpty()) {
                            throw new IllegalArgumentException("Tu khoa tim kiem khong duoc de trong!");
                        }

                        manager.searchTaskByName(searchName);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Du lieu nhap sai: " + e.getMessage());
                    }
                    break;

                case 6:
                    manager.taskStatistics();
                    break;

                case 7:
                    System.out.println("Dang dong ung dung. Tam biet!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Chuc nang khong ton tai. Vui long chon lai.");
            }
        }
    }
}

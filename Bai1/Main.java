package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MovieManagement manager = new MovieManagement();
        Scanner scanner = new Scanner(System.in, "UTF-8");

        while (true) {
            System.out.println("\n=== CHƯƠNG TRÌNH QUẢN LÝ PHIM ===");
            System.out.println("1. Thêm phim mới");
            System.out.println("2. Hiển thị danh sách phim");
            System.out.println("3. Sửa thông tin phim");
            System.out.println("4. Xóa phim");
            System.out.println("5. Thoát chương trình");
            System.out.print("Mời bạn chọn chức năng (1-5): ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Định dạng không hợp lệ! Vui lòng chọn một số nguyên từ 1 đến 5.");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Nhập tiêu đề phim (Bắt buộc): ");
                        String title = scanner.nextLine().trim();
                        if (title.isEmpty()) {
                            throw new IllegalArgumentException("Tiêu đề phim không được phép để trống!");
                        }

                        System.out.print("Nhập tên đạo diễn: ");
                        String director = scanner.nextLine().trim();

                        System.out.print("Nhập năm phát hành: ");
                        int year;
                        try {
                            year = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Năm phát hành phải là một số nguyên hợp lệ!");
                        }

                        manager.addMovie(title, director, year);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Dữ liệu đầu vào sai: " + e.getMessage());
                    }
                    break;

                case 2:
                    manager.listMovies();
                    break;

                case 3:
                    try {
                        System.out.print("Nhập ID bộ phim cần sửa: ");
                        int id;
                        try {
                            id = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("ID của phim phải là một số nguyên!");
                        }

                        System.out.print("Nhập tiêu đề mới (Bắt buộc): ");
                        String title = scanner.nextLine().trim();
                        if (title.isEmpty()) {
                            throw new IllegalArgumentException("Tiêu đề mới không được để trống!");
                        }

                        System.out.print("Nhập tên đạo diễn mới: ");
                        String director = scanner.nextLine().trim();

                        System.out.print("Nhập năm phát hành mới: ");
                        int year;
                        try {
                            year = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Năm phát hành mới phải là số nguyên!");
                        }

                        manager.updateMovie(id, title, director, year);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Dữ liệu đầu vào sai: " + e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        System.out.print("Nhập ID bộ phim cần xóa: ");
                        int id;
                        try {
                            id = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("ID phim muốn xóa phải là một số nguyên!");
                        }

                        manager.deleteMovie(id);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Dữ liệu đầu vào sai: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.println("Đang đóng ứng dụng quản lý phim. Hẹn gặp lại bạn!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Chức năng không nằm trong danh mục. Vui lòng chọn lại từ 1 đến 5.");
            }
        }
    }
}
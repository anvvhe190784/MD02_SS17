package org.example;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MovieManagement {
    private static final String URL = "jdbc:postgresql://localhost:5432/quan_ly_phim";
    private static final String USER = "postgres";
    private static final String PASSWORD = "admin";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void addMovie(String title, String director, int year) {
        String sql = "{call add_movie(?, ?, ?)}";
        try (Connection c = getConnection();
             CallableStatement cs = c.prepareCall(sql)) {

            cs.setString(1, title);
            cs.setString(2, director);
            cs.setInt(3, year);
            cs.execute();
            System.out.println(" Thêm phim mới thành công!");

        } catch (SQLException e) {
            System.err.println(" Lỗi cơ sở dữ liệu khi thêm phim: " + e.getMessage());
        }
    }

    public void listMovies() {
        String sql = "select * from list_movies()";
        try (Connection c = getConnection();
             CallableStatement cs = c.prepareCall(sql);
             ResultSet rs = cs.executeQuery()) {

            System.out.println("\n====================== DANH SÁCH PHIM ======================");
            System.out.printf("%-5s %-30s %-20s %-10s\n", "ID", "Tiêu đề", "Đạo diễn", "Năm SX");
            System.out.println("------------------------------------------------------------");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String director = rs.getString("director");
                int year = rs.getInt("year");
                System.out.printf("%-5d %-30s %-20s %-10d\n", id, title, director, year);
            }

            if (!hasData) {
                System.out.println("Hiện tại chưa có bộ phim nào trong cơ sở dữ liệu.");
            }
            System.out.println("============================================================");

        } catch (SQLException e) {
            System.err.println("Lỗi cơ sở dữ liệu khi tải danh sách: " + e.getMessage());
        }
    }

    public void updateMovie(int id, String title, String director, int year) {
        String sql = "{call update_movie(?, ?, ?, ?)}";
        try (Connection c = getConnection();
             CallableStatement cs = c.prepareCall(sql)) {

            cs.setInt(1, id);
            cs.setString(2, title);
            cs.setString(3, director);
            cs.setInt(4, year);
            cs.execute();
            System.out.println("Cập nhật thông tin phim thành công!");

        } catch (SQLException e) {
            System.err.println("Lỗi cơ sở dữ liệu khi cập nhật phim: " + e.getMessage());
        }
    }

    public void deleteMovie(int id) {
        String sql = "{call delete_movie(?)}";
        try (Connection c = getConnection();
             CallableStatement cs = c.prepareCall(sql)) {

            cs.setInt(1, id);
            cs.execute();
            System.out.println("Xóa bộ phim thành công!");

        } catch (SQLException e) {
            System.err.println("Lỗi cơ sở dữ liệu khi xóa phim: " + e.getMessage());
        }
    }
}

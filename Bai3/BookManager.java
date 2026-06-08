package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookManager {
    private static final String URL = "jdbc:postgresql://localhost:5432/library_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "admin";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private boolean isBookExist(String title, String author) {
        String sql = "select count(*) from books where title = ? and author = ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.setString(2, author);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Loi he thong: " + e.getMessage());
        }
        return false;
    }

    private boolean isIdExist(int id) {
        String sql = "select count(*) from books where id = ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Loi he thong: " + e.getMessage());
        }
        return false;
    }

    public void addBook(Book book) {
        if (isBookExist(book.getTitle(), book.getAuthor())) {
            System.out.println("Loi: Sach nay da ton tai trong thu vien!");
            return;
        }

        String sql = "insert into books (title, author, published_year, price) values (?, ?, ?, ?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPublishedYear());
            ps.setDouble(4, book.getPrice());
            ps.executeUpdate();
            System.out.println("Them sach moi thanh cong!");
        } catch (SQLException e) {
            System.err.println("Loi khi them sach: " + e.getMessage());
        }
    }

    public void updateBook(int id, Book book) {
        if (!isIdExist(id)) {
            System.out.println("Loi: Khong tim thay ma sach can cap nhat!");
            return;
        }

        String sql = "update books set title = ?, author = ?, published_year = ?, price = ? where id = ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPublishedYear());
            ps.setDouble(4, book.getPrice());
            ps.setInt(5, id);
            ps.executeUpdate();
            System.out.println("Cap nhat thong tin sach thanh cong!");
        } catch (SQLException e) {
            System.err.println("Loi khi cap nhat sach: " + e.getMessage());
        }
    }

    public void deleteBook(int id) {
        if (!isIdExist(id)) {
            System.out.println("Loi: Khong tim thay ma sach can xoa!");
            return;
        }

        String sql = "delete from books where id = ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Xoa sach thanh cong!");
        } catch (SQLException e) {
            System.err.println("Loi khi xoa sach: " + e.getMessage());
        }
    }

    public void findBooksByAuthor(String author) {
        String sql = "select * from books where author ilike ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + author + "%");
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\n=== KET QUA TIM KIEM ===");
                System.out.printf("%-5s %-30s %-20s %-10s %-15s\n", "ID", "Tieu de", "Tac gia", "Nam SX", "Gia ban");
                System.out.println("-------------------------------------------------------------------------------------");

                boolean hasData = false;
                while (rs.next()) {
                    hasData = true;
                    System.out.printf("%-5d %-30s %-20s %-10d %-15.2f\n",
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getInt("published_year"),
                            rs.getDouble("price")
                    );
                }

                if (!hasData) {
                    System.out.println("Khong tim thay quyen sach nao cua tac gia nay.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Loi khi tim kiem: " + e.getMessage());
        }
    }

    public void listAllBooks() {
        String sql = "select * from books";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n====================== DANH SACH SACH TRONG THU VIEN ======================");
            System.out.printf("%-5s %-30s %-20s %-10s %-15s\n", "ID", "Tieu de", "Tac gia", "Nam SX", "Gia ban");
            System.out.println("-------------------------------------------------------------------------------------");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("%-5d %-30s %-20s %-10d %-15.2f\n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("published_year"),
                        rs.getDouble("price")
                );
            }

            if (!hasData) {
                System.out.println("Hien tai thu vien chua co sach.");
            }
            System.out.println("=====================================================================================");

        } catch (SQLException e) {
            System.err.println("Loi khi tai danh sach: " + e.getMessage());
        }
    }
}

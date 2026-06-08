package org.example;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TaskManagement {
    private static final String URL = "jdbc:postgresql://localhost:5432/todo_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "admin";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void addTask(String taskName, String status) {
        String sql = "{call add_task(?, ?)}";
        try (Connection c = getConnection();
             CallableStatement cs = c.prepareCall(sql)) {

            cs.setString(1, taskName);
            cs.setString(2, status);
            cs.execute();
            System.out.println("Them cong viec moi thanh cong!");

        } catch (SQLException e) {
            System.err.println("Loi co so du lieu: " + e.getMessage());
        }
    }

    public void listTasks() {
        String sql = "select * from list_tasks()";
        try (Connection c = getConnection();
             CallableStatement cs = c.prepareCall(sql);
             ResultSet rs = cs.executeQuery()) {

            System.out.println("\n=== DANH SACH CONG VIEC ===");
            System.out.printf("%-5s %-40s %-20s\n", "ID", "Ten cong viec", "Trang thai");
            System.out.println("-----------------------------------------------------------------");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                int id = rs.getInt("id");
                String taskName = rs.getString("task_name");
                String status = rs.getString("status");
                System.out.printf("%-5d %-40s %-20s\n", id, taskName, status);
            }

            if (!hasData) {
                System.out.println("Khong co cong viec nao trong danh sach.");
            }

        } catch (SQLException e) {
            System.err.println("Loi co so du lieu: " + e.getMessage());
        }
    }

    public void updateTaskStatus(int taskId, String status) {
        String sql = "{call update_task_status(?, ?)}";
        try (Connection c = getConnection();
             CallableStatement cs = c.prepareCall(sql)) {

            cs.setInt(1, taskId);
            cs.setString(2, status);
            cs.execute();
            System.out.println("Cap nhat trang thai thanh cong!");

        } catch (SQLException e) {
            System.err.println("Loi co so du lieu: " + e.getMessage());
        }
    }

    public void deleteTask(int taskId) {
        String sql = "{call delete_task(?)}";
        try (Connection c = getConnection();
             CallableStatement cs = c.prepareCall(sql)) {

            cs.setInt(1, taskId);
            cs.execute();
            System.out.println("Xoa cong viec thanh cong!");

        } catch (SQLException e) {
            System.err.println("Loi co so du lieu: " + e.getMessage());
        }
    }

    public void searchTaskByName(String taskName) {
        String sql = "select * from search_task_by_name(?)";
        try (Connection c = getConnection();
             CallableStatement cs = c.prepareCall(sql)) {

            cs.setString(1, taskName);
            try (ResultSet rs = cs.executeQuery()) {
                System.out.println("\n=== KET QUA TIM KIEM ===");
                System.out.printf("%-5s %-40s %-20s\n", "ID", "Ten cong viec", "Trang thai");
                System.out.println("-----------------------------------------------------------------");

                boolean hasData = false;
                while (rs.next()) {
                    hasData = true;
                    int id = rs.getInt("id");
                    String name = rs.getString("task_name");
                    String status = rs.getString("status");
                    System.out.printf("%-5d %-40s %-20s\n", id, name, status);
                }

                if (!hasData) {
                    System.out.println("Khong tim thay cong viec nao phu hop.");
                }
            }

        } catch (SQLException e) {
            System.err.println("Loi co so du lieu: " + e.getMessage());
        }
    }

    public void taskStatistics() {
        String sql = "select * from task_statistics()";
        try (Connection c = getConnection();
             CallableStatement cs = c.prepareCall(sql);
             ResultSet rs = cs.executeQuery()) {

            System.out.println("\n=== THONG KE CONG VIEC ===");
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                String status = rs.getString("status");
                long count = rs.getLong("count");
                System.out.println("Trang thai: " + status + " - So luong: " + count);
            }

            if (!hasData) {
                System.out.println("Chua co du lieu de thong ke.");
            }

        } catch (SQLException e) {
            System.err.println("Loi co so du lieu: " + e.getMessage());
        }
    }
}

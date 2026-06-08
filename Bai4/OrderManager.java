package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderManager {
    private static final String URL = "jdbc:postgresql://localhost:5432/shop_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "admin";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public boolean isProductExist(String name) {
        String sql = "select count(*) from products where name = ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, name);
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

    public boolean isCustomerExist(int id) {
        String sql = "select count(*) from customers where id = ?";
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

    public boolean isEmailExist(String email) {
        String sql = "select count(*) from customers where email = ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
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

    public Product getProductById(int id) {
        String sql = "select * from products where id = ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Product p = new Product();
                    p.setId(rs.getInt("id"));
                    p.setName(rs.getString("name"));
                    p.setPrice(rs.getDouble("price"));
                    return p;
                }
            }
        } catch (SQLException e) {
            System.err.println("Loi he thong: " + e.getMessage());
        }
        return null;
    }

    public void addProduct(Product product) {
        if (isProductExist(product.getName())) {
            System.out.println("Loi: Ten san pham nay gia da ton tai!");
            return;
        }

        String sql = "insert into products (name, price) values (?, ?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, product.getName());
            ps.setDouble(2, product.getPrice());
            ps.executeUpdate();
            System.out.println("Them san pham moi thanh cong!");
        } catch (SQLException e) {
            System.err.println("Loi khi them san pham: " + e.getMessage());
        }
    }

    public void updateCustomer(int customerId, Customer customer) {
        if (!isCustomerExist(customerId)) {
            System.out.println("Loi: Khong tim thay ma khach hang can cap nhat!");
            return;
        }

        String sql = "update customers set name = ?, email = ? where id = ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, customer.getName());
            ps.setString(2, customer.getEmail());
            ps.setInt(3, customerId);
            ps.executeUpdate();
            System.out.println("Cap nhat thong tin khach hang thanh cong!");
        } catch (SQLException e) {
            System.err.println("Loi khi cap nhat khach hang: " + e.getMessage());
        }
    }

    public void createOrder(Order order) {
        if (!isCustomerExist(order.getCustomerId())) {
            System.out.println("Loi: Khong tim thay ma khach hang de tao don hang!");
            return;
        }

        String sql = "insert into orders (customer_id, order_date, total_amount) values (?, ?, ?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, order.getCustomerId());
            ps.setDate(2, order.getOrderDate());
            ps.setDouble(3, order.getTotalAmount());
            ps.executeUpdate();
            System.out.println("Tao don hang thanh cong!");
        } catch (SQLException e) {
            System.err.println("Loi khi tao don hang: " + e.getMessage());
        }
    }

    public void listAllOrders() {
        String sql = "select o.id, c.name, o.order_date, o.total_amount from orders o join customers c on o.customer_id = c.id";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n====================== DANH SACH DON HANG ======================");
            System.out.printf("%-5s %-25s %-15s %-15s\n", "ID", "Ten khach hang", "Ngay dat", "Tong tien");
            System.out.println("----------------------------------------------------------------");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("%-5d %-25s %-15s %-15.2f\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDate("order_date"),
                        rs.getDouble("total_amount")
                );
            }

            if (!hasData) {
                System.out.println("Hien tai chua hoa don hang nao.");
            }
            System.out.println("================================================================");

        } catch (SQLException e) {
            System.err.println("Loi khi tai danh sach: " + e.getMessage());
        }
    }

    public void getOrdersByCustomer(int customerId) {
        if (!isCustomerExist(customerId)) {
            System.out.println("Loi: Khong tim thay ma khach hang trong he thong!");
            return;
        }

        String sql = "select o.id, c.name, o.order_date, o.total_amount from orders o join customers c on o.customer_id = c.id where o.customer_id = ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\n=== DANH SACH DON HANG CUA KHACH HANG ===");
                System.out.printf("%-5s %-25s %-15s %-15s\n", "ID", "Ten khach hang", "Ngay dat", "Tong tien");
                System.out.println("----------------------------------------------------------------");

                boolean hasData = false;
                while (rs.next()) {
                    hasData = true;
                    System.out.printf("%-5d %-25s %-15s %-15.2f\n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getDate("order_date"),
                            rs.getDouble("total_amount")
                    );
                }

                if (!hasData) {
                    System.out.println("Khong tim thay don hang nao phu hop cho khach hang nay.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Loi khi tim kiem don hang: " + e.getMessage());
        }
    }

    public void addCustomer(Customer customer) {
        if (isEmailExist(customer.getEmail())) {
            System.out.println("Loi: Email nay da ton tai.");
            return;
        }

        String sql = "insert into customers (name, email) values (?, ?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, customer.getName());
            ps.setString(2, customer.getEmail());
            ps.executeUpdate();
            System.out.println("Them khach hang moi thanh cong!");
        } catch (SQLException e) {
            System.err.println("Loi khi them khach hang: " + e.getMessage());
        }
    }
}

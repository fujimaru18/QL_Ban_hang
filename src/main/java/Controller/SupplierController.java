package Controller;

import Model.Supplier;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import db.DBConnection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SupplierController {

    public List<Supplier> getAll() {
        List<Supplier> list = new ArrayList<>();
        String sql = "SELECT * FROM suppliers";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Supplier s = new Supplier(
                        rs.getInt("supplierId"),
                        rs.getString("supplierName"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getString("email")
                );
                list.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insert(Supplier s) {
        String sql = "INSERT INTO suppliers(supplierName, phone, address, email) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getPhone_number());
            ps.setString(3, s.getAddress());
            ps.setString(4, s.getEmail());

            int affectedRow = ps.executeUpdate();
            if (affectedRow == 0) {
                System.err.println("Không có NCC nào được thêm !!!");
                return false;
            }
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                s.setsupplierId(rs.getInt(1));
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Supplier s) {
        String sql = "UPDATE suppliers SET supplierName = ?, phone = ?, address = ?, email = ? WHERE supplierId = ?";
        
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, s.getName());
            ps.setString(2, s.getPhone_number());
            ps.setString(3, s.getAddress());
            ps.setString(4, s.getEmail());
            ps.setInt(5, s.getsupplierId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM suppliers WHERE supplierId = ?";
        
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Supplier> searchByName(String keyword) {
        List<Supplier> result = new ArrayList<>();
        String sql = "SELECT * FROM suppliers WHERE supplierName LIKE ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Supplier s = new Supplier(
                        rs.getInt("supplierId"),
                        rs.getString("supplierName"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getString("email")
                );
                result.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
}
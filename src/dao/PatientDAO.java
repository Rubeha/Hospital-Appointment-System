package dao;

import db.DBConnection;
import model.Patient;

import java.sql.*;

public class PatientDAO {

    // Register new patient
    public boolean registerPatient(Patient p) {
        String sql = "INSERT INTO patients (patient_id, full_name, email, password, phone, age, gender) "
                   + "VALUES (patient_seq.NEXTVAL, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, p.getFullName());
            ps.setString(2, p.getEmail());
            ps.setString(3, p.getPassword());
            ps.setString(4, p.getPhone());
            ps.setInt(5, p.getAge());
            ps.setString(6, p.getGender());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Register failed: " + e.getMessage());
            return false;
        }
    }

    // Login patient
    public Patient loginPatient(String email, String password) {
        String sql = "SELECT * FROM patients WHERE email = ? AND password = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Patient(
                    rs.getInt("patient_id"),
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("phone"),
                    rs.getInt("age"),
                    rs.getString("gender")
                );
            }
        } catch (SQLException e) {
            System.out.println("❌ Login failed: " + e.getMessage());
        }
        return null;
    }
}
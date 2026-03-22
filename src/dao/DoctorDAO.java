package dao;

import db.DBConnection;
import model.Doctor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {

    // Get all doctors
    public List<Doctor> getAllDoctors() {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT * FROM doctors";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                doctors.add(new Doctor(
                    rs.getInt("doctor_id"),
                    rs.getString("full_name"),
                    rs.getString("specialization"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("available_days")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Fetch doctors failed: " + e.getMessage());
        }
        return doctors;
    }

    // Get doctors by specialization
    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT * FROM doctors WHERE LOWER(specialization) = LOWER(?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, specialization);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                doctors.add(new Doctor(
                    rs.getInt("doctor_id"),
                    rs.getString("full_name"),
                    rs.getString("specialization"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("available_days")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Fetch by specialization failed: " + e.getMessage());
        }
        return doctors;
    }

    // Add doctor (admin only)
    public boolean addDoctor(Doctor d) {
        String sql = "INSERT INTO doctors (doctor_id, full_name, specialization, email, phone, available_days) "
                   + "VALUES (doctor_seq.NEXTVAL, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, d.getFullName());
            ps.setString(2, d.getSpecialization());
            ps.setString(3, d.getEmail());
            ps.setString(4, d.getPhone());
            ps.setString(5, d.getAvailableDays());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Add doctor failed: " + e.getMessage());
            return false;
        }
    }

    // Delete doctor (admin only)
    public boolean deleteDoctor(int doctorId) {
        String sql = "DELETE FROM doctors WHERE doctor_id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, doctorId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Delete doctor failed: " + e.getMessage());
            return false;
        }
    }
}
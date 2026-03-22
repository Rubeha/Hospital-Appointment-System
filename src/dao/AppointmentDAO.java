package dao;

import db.DBConnection;
import model.Appointment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

    // Book appointment
    public boolean bookAppointment(Appointment a) {
        String sql = "INSERT INTO appointments (appointment_id, patient_id, doctor_id, appointment_date, status, reason) "
                   + "VALUES (appt_seq.NEXTVAL, ?, ?, ?, 'PENDING', ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, a.getPatientId());
            ps.setInt(2, a.getDoctorId());
            ps.setDate(3, new java.sql.Date(a.getAppointmentDate().getTime()));
            ps.setString(4, a.getReason());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Booking failed: " + e.getMessage());
            return false;
        }
    }

    // View appointments by patient
    public List<Appointment> getAppointmentsByPatient(int patientId) {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM appointments WHERE patient_id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Appointment(
                    rs.getInt("appointment_id"),
                    rs.getInt("patient_id"),
                    rs.getInt("doctor_id"),
                    rs.getDate("appointment_date"),
                    rs.getString("status"),
                    rs.getString("reason")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Fetch appointments failed: " + e.getMessage());
        }
        return list;
    }

    // Cancel appointment
    public boolean cancelAppointment(int appointmentId) {
        String sql = "UPDATE appointments SET status = 'CANCELLED' WHERE appointment_id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, appointmentId);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Cancel failed: " + e.getMessage());
            return false;
        }
    }

    // View all appointments (admin only)
    public List<Appointment> getAllAppointments() {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM appointments";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Appointment(
                    rs.getInt("appointment_id"),
                    rs.getInt("patient_id"),
                    rs.getInt("doctor_id"),
                    rs.getDate("appointment_date"),
                    rs.getString("status"),
                    rs.getString("reason")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Fetch all appointments failed: " + e.getMessage());
        }
        return list;
    }
}
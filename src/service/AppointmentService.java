package service;

import dao.AppointmentDAO;
import model.Appointment;
import java.util.Date;
import java.util.List;

public class AppointmentService {
    private AppointmentDAO appointmentDAO = new AppointmentDAO();

    public boolean bookAppointment(int patientId, int doctorId,
                                   Date date, String reason) {
        Appointment a = new Appointment(0, patientId, doctorId, date, "PENDING", reason);
        return appointmentDAO.bookAppointment(a);
    }

    public List<Appointment> getMyAppointments(int patientId) {
        return appointmentDAO.getAppointmentsByPatient(patientId);
    }

    public boolean cancelAppointment(int appointmentId) {
        return appointmentDAO.cancelAppointment(appointmentId);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentDAO.getAllAppointments();
    }
}
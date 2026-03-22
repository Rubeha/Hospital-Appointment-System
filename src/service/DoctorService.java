package service;

import dao.DoctorDAO;
import model.Doctor;
import java.util.List;

public class DoctorService {
    private DoctorDAO doctorDAO = new DoctorDAO();

    public List<Doctor> getAllDoctors() {
        return doctorDAO.getAllDoctors();
    }

    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        return doctorDAO.getDoctorsBySpecialization(specialization);
    }

    public boolean addDoctor(String fullName, String specialization,
                             String email, String phone, String availableDays) {
        Doctor d = new Doctor(0, fullName, specialization, email, phone, availableDays);
        return doctorDAO.addDoctor(d);
    }

    public boolean deleteDoctor(int doctorId) {
        return doctorDAO.deleteDoctor(doctorId);
    }
}
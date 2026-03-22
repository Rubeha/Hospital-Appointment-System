package service;

import dao.PatientDAO;
import model.Patient;

public class PatientService {
    private PatientDAO patientDAO = new PatientDAO();

    public boolean registerPatient(String fullName, String email, String password,
                                   String phone, int age, String gender) {
        Patient p = new Patient(0, fullName, email, password, phone, age, gender);
        return patientDAO.registerPatient(p);
    }

    public Patient loginPatient(String email, String password) {
        return patientDAO.loginPatient(email, password);
    }
}
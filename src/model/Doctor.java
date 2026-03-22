package model;

public class Doctor {
    private int doctorId;
    private String fullName;
    private String specialization;
    private String email;
    private String phone;
    private String availableDays;

    public Doctor() {}

    public Doctor(int doctorId, String fullName, String specialization,
                  String email, String phone, String availableDays) {
        this.doctorId       = doctorId;
        this.fullName       = fullName;
        this.specialization = specialization;
        this.email          = email;
        this.phone          = phone;
        this.availableDays  = availableDays;
    }

    public int getDoctorId()            { return doctorId; }
    public String getFullName()         { return fullName; }
    public String getSpecialization()   { return specialization; }
    public String getEmail()            { return email; }
    public String getPhone()            { return phone; }
    public String getAvailableDays()    { return availableDays; }

    public void setDoctorId(int doctorId)               { this.doctorId = doctorId; }
    public void setFullName(String fullName)             { this.fullName = fullName; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public void setEmail(String email)                   { this.email = email; }
    public void setPhone(String phone)                   { this.phone = phone; }
    public void setAvailableDays(String availableDays)   { this.availableDays = availableDays; }
}
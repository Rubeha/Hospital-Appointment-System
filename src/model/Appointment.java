package model;

import java.util.Date;

public class Appointment {
    private int appointmentId;
    private int patientId;
    private int doctorId;
    private Date appointmentDate;
    private String status;
    private String reason;

    public Appointment() {}

    public Appointment(int appointmentId, int patientId, int doctorId,
                       Date appointmentDate, String status, String reason) {
        this.appointmentId   = appointmentId;
        this.patientId       = patientId;
        this.doctorId        = doctorId;
        this.appointmentDate = appointmentDate;
        this.status          = status;
        this.reason          = reason;
    }

    public int getAppointmentId()       { return appointmentId; }
    public int getPatientId()           { return patientId; }
    public int getDoctorId()            { return doctorId; }
    public Date getAppointmentDate()    { return appointmentDate; }
    public String getStatus()           { return status; }
    public String getReason()           { return reason; }

    public void setAppointmentId(int appointmentId)         { this.appointmentId = appointmentId; }
    public void setPatientId(int patientId)                 { this.patientId = patientId; }
    public void setDoctorId(int doctorId)                   { this.doctorId = doctorId; }
    public void setAppointmentDate(Date appointmentDate)    { this.appointmentDate = appointmentDate; }
    public void setStatus(String status)                    { this.status = status; }
    public void setReason(String reason)                    { this.reason = reason; }
}
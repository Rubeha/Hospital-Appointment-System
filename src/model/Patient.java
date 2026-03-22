package model;

public class Patient {
    private int patientId;
    private String fullName;
    private String email;
    private String password;
    private String phone;
    private int age;
    private String gender;

    public Patient() {}

    public Patient(int patientId, String fullName, String email,
                   String password, String phone, int age, String gender) {
        this.patientId = patientId;
        this.fullName  = fullName;
        this.email     = email;
        this.password  = password;
        this.phone     = phone;
        this.age       = age;
        this.gender    = gender;
    }

    public int getPatientId()       { return patientId; }
    public String getFullName()     { return fullName; }
    public String getEmail()        { return email; }
    public String getPassword()     { return password; }
    public String getPhone()        { return phone; }
    public int getAge()             { return age; }
    public String getGender()       { return gender; }

    public void setPatientId(int patientId)     { this.patientId = patientId; }
    public void setFullName(String fullName)     { this.fullName = fullName; }
    public void setEmail(String email)           { this.email = email; }
    public void setPassword(String password)     { this.password = password; }
    public void setPhone(String phone)           { this.phone = phone; }
    public void setAge(int age)                  { this.age = age; }
    public void setGender(String gender)         { this.gender = gender; }
}
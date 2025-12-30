package Model;

public class Appointment {
    private int id;
    private int doctorId;
    private String doctorName;
    private int patientId;
    private String patientName;
    private String appDate;

    // Boş Constructor
    public Appointment() {}

    // Getter ve Setter Metotları (Örn: setId, getId...)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getAppDate() { return appDate; }
    public void setAppDate(String appDate) { this.appDate = appDate; }
}
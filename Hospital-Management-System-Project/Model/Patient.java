package Model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class Patient implements Displayable {
    private String name;
    private int age;
    private String gender;
    private LocalDate date_of_birth; 
    private String phone;
    private List<Appointment> appointments;
    private static int patientCount = 0;

    public Patient(String name, int age, String gender, String dobString, String phone) {
        setName(name);
        setAge(age);
        setGender(gender);
        this.date_of_birth = LocalDate.parse(dobString);
        setPhone(phone);
        this.appointments = new ArrayList<>();
        patientCount++;
    }

    public void setName(String name) { this.name = (name == null || name.length() < 2) ? "Invalid Name" : name; }
    public void setAge(int age) { this.age = (age < 0 || age > 150) ? 0 : age; }
    public void setGender(String gender) { this.gender = gender; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getName() { return name; }
    public String getDate_of_birth() { return "DOB: " + date_of_birth.toString(); }
    public String getPhone() { return phone; }
    public static int getPatientCount() { return patientCount; }

    public boolean addAppointment(Appointment appointment) {
        if (appointment == null) return false;
        appointments.add(appointment);
        return true;
    }

    public List<Appointment> getAppointments() { return new ArrayList<>(appointments); }
    public int getAppointmentCount() { return appointments.size(); }
    
    public int getActiveAppointmentCount() {
        return (int) appointments.stream().filter(Appointment::isActive).count();
    }

    @Override
    public void display() {
        System.out.println("Patient: " + name + " | DOB: " + date_of_birth);
    }

    @Override
    public String getSummary() {
        return name + " (Age: " + age + ", Appointments: " + appointments.size() + ")";
    }

   public String getPatientSummary() {
    return "Patient: " + name + 
           " | Gender: " + gender +  // <--- Adding this "uses" the field!
           " | Age: " + age + 
           " | DOB: " + date_of_birth + 
           " | Appts: " + getAppointmentCount();
    }
}
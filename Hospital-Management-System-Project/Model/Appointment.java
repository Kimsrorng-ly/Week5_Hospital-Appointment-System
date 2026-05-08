package Model;

public class Appointment implements Displayable, StatusManageable {
    private String id;
    private Patient patient;
    private Doctor doctor;
    private TimeSlot timeSlot;
    private AppointmentStatus status;
    private double fee;
    private static int totalAppointmentsCreated = 0;

    public Appointment(String id, Patient patient, Doctor doctor, TimeSlot timeSlot) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.timeSlot = timeSlot;
        this.status = AppointmentStatus.BOOKED;
        this.fee = (doctor != null) ? doctor.getHourlyRate() : 0.0;
        totalAppointmentsCreated++;
    }

    public String getId() { return "REF-" + id.toUpperCase(); }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public TimeSlot getTimeSlot() { return timeSlot; }
    public String getDate() { return (timeSlot != null) ? timeSlot.getDate().toString() : "Not Set"; }
    public String getTime() { return (timeSlot != null) ? timeSlot.getStart() : "Not Set"; }
    public AppointmentStatus getStatus() { return status; }
    public String getStatusDisplay() { return status.getDisplayValue(); }
    public double getFee() { return fee * 1.10; }
    public static int getTotalAppointmentsCreated() { return totalAppointmentsCreated; }

    public boolean isActive() { return status == AppointmentStatus.BOOKED || status == AppointmentStatus.RESCHEDULED; }
    public boolean canBeCancelled() { return status == AppointmentStatus.BOOKED; }
    
    public void cancel() { 
        if (canBeCancelled()) {
            this.status = AppointmentStatus.CANCELLED; 
            if (timeSlot != null) timeSlot.setAvailable(true);
        }
    }

    public boolean markAsCompleted() {
        if (status == AppointmentStatus.BOOKED) {
            this.status = AppointmentStatus.COMPLETED;
            return true;
        }
        return false;
    }

    @Override
    public void setStatus(AppointmentStatus status) { this.status = status; }
    @Override
    public boolean hasStatus(AppointmentStatus status) { return this.status == status; }

    @Override
    public void display() {
        System.out.println("Appt: " + getId() + " | " + patient.getName() + " with " + doctor.getName());
    }

    @Override
    public String getSummary() {
        return getId() + " | " + getDate() + " | " + getStatusDisplay();
    }

    @Override
    public String toString() {
        return "Receipt " + getId() + " | Patient: " + patient.getName() + " | Doctor: " + doctor.getName() + 
               " | Date: " + getDate() + " | Fee: $" + String.format("%.2f", getFee());
    }

    public String getAppointmentSummary() {
        return getId() + " - " + getDate() + " at " + getTime() + " [" + getStatusDisplay() + "]";
    }
}
package Model;

import java.util.ArrayList;
import java.util.List;

public class Doctor implements Displayable {
    private String name;
    private String specialist;
    private double hourlyRate;
    private Schedule schedule;
    private List<Appointment> appointments;
    private static int doctorCount = 0;

    public Doctor(String name, String specialist, double hourlyRate, Schedule schedule) {
        setName(name);
        setSpecialist(specialist);
        this.hourlyRate = hourlyRate;
        this.schedule = schedule;
        this.appointments = new ArrayList<>();
        doctorCount++;
    }

    public void setName(String name) { this.name = name; }
    public void setSpecialist(String specialist) { this.specialist = specialist; }
    public void setHourlyRate(double rate, String pass) { if(pass.equals("ADMIN123")) this.hourlyRate = rate; }

    public String getName() { return "Dr. " + name; }
    public String getSpecialist() { return specialist.toUpperCase(); }
    public double getHourlyRate() { return hourlyRate; }
    public Schedule getSchedule() { return schedule; }
    public static int getDoctorCount() { return doctorCount; }

    public boolean hasConflictingAppointment(TimeSlot timeSlot) {
        for (Appointment apt : appointments) {
            if (!apt.isActive()) continue;
            TimeSlot existing = apt.getTimeSlot();
            if (existing.getDate().equals(timeSlot.getDate())) {
                if (timeSlot.getStartTime().isBefore(existing.getEndTime()) && 
                    timeSlot.getEndTime().isAfter(existing.getStartTime())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean addAppointment(Appointment appointment) {
        if (appointment == null || hasConflictingAppointment(appointment.getTimeSlot())) return false;
        appointments.add(appointment);
        return true;
    }

    public void removeAppointment(Appointment apt) { appointments.remove(apt); }
    public List<Appointment> getAppointments() { return new ArrayList<>(appointments); }
    public int getAppointmentCount() { return appointments.size(); }
    public int getActiveAppointmentCount() { return (int) appointments.stream().filter(Appointment::isActive).count(); }

    @Override
    public void display() {
        System.out.println(getName() + " | " + getSpecialist() + " | Appts: " + getAppointmentCount());
    }

    @Override
    public String getSummary() {
        return getName() + " (" + specialist + ")";
    }

    public String getDoctorSummary() {
        return getName() + " | Specialty: " + getSpecialist() + " | Appts: " + getAppointmentCount();
    }

    public int getAvailableSlotCount() {
        if (schedule == null) return 0;
        return (int) schedule.getSlots().stream().filter(TimeSlot::isAvailable).count();
    }
}
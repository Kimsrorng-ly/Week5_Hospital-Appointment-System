package Model;

import java.time.LocalDate;
import java.time.LocalTime;

public class TimeSlot implements Displayable, Bookable {
    private LocalDate date;
    private LocalTime start;
    private LocalTime end;
    private boolean isAvailable;

    public TimeSlot(String dateStr, String startStr, String endStr) {
        // Automatically parses "YYYY-MM-DD" and "HH:MM"
        this.date = LocalDate.parse(dateStr);
        this.start = LocalTime.parse(startStr);
        this.end = LocalTime.parse(endStr);
        this.isAvailable = true;
    }

    public void setDate(String dateStr) { this.date = LocalDate.parse(dateStr); }
    public void setAvailable(boolean isAvailable) { this.isAvailable = isAvailable; }

    public LocalDate getDate() { return date; }
    public LocalTime getStartTime() { return start; }
    public LocalTime getEndTime() { return end; }

    public String getStart() { return start.toString() + " hrs"; }
    public String getEnd() { return end.toString() + " hrs"; }

    // Helper for Appointment.java toString
    public String getStartRaw() { return start.toString(); }
    public String getEndRaw() { return end.toString(); }

    @Override
    public boolean isAvailable() { return isAvailable; }

    @Override
    public void book() { this.isAvailable = false; }

    @Override
    public void release() { this.isAvailable = true; }

    @Override
    public void display() {
        System.out.println("Date: " + date + " | Time: " + start + " to " + end + " | " + (isAvailable ? "Available" : "Booked"));
    }

    @Override
    public String getSummary() {
        return date + " " + start + "-" + end + " (" + (isAvailable ? "Available" : "Booked") + ")";
    }
}
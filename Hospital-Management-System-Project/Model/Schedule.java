package Model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalTime;

public class Schedule implements Displayable, Bookable {
    private String day;
    private List<TimeSlot> slots;
    private LocalTime startTime;
    private LocalTime endTime;
    private boolean isAvailable;

    public Schedule(String day, List<TimeSlot> slots, String startStr, String endStr, boolean isAvailable) {
        this.day = day;
        this.slots = (slots != null) ? slots : new ArrayList<>();
        this.startTime = LocalTime.parse(startStr);
        this.endTime = LocalTime.parse(endStr);
        this.isAvailable = isAvailable;
    }

    public String getDay() { return day; }
    public List<TimeSlot> getSlots() { return isAvailable ? slots : new ArrayList<>(); }
    public String getShiftDuration() { return startTime + " to " + endTime; }

    @Override
    public boolean isAvailable() { return isAvailable && !slots.isEmpty(); }
    @Override
    public void book() { this.isAvailable = false; }
    @Override
    public void release() { this.isAvailable = true; }

    @Override
    public void display() {
        System.out.println("Day: " + day + " | Shift: " + getShiftDuration());
    }

    @Override
    public String getSummary() {
        long avail = slots.stream().filter(TimeSlot::isAvailable).count();
        return day + " (" + getShiftDuration() + ") - " + avail + " slots avail";
    }
}
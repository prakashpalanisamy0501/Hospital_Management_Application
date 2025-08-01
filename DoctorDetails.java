package HospitalManagementApplication;

import java.util.List;

public class DoctorDetails {
    private static int nextDoctorId = 301;
    private String doctorID;
    private String doctorName;
    private int experience;
    private String specialization;
    private int fee;
    private List<AvailableSlotDetails> availableSlots;

    public DoctorDetails(String doctorName, int experience, String specialization, int fee, List<AvailableSlotDetails> availableSlots) {
        this.doctorID = "DID" + nextDoctorId++;
        setDoctorName(doctorName);
        setExperience(experience);
        setSpecialization(specialization);
        setFee(fee);
        setAvailableSlots(availableSlots);
    }

    public String getDoctorID() {
        return doctorID;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public int getExperience() {
        return experience;
    }

    public String getSpecialization() {
        return specialization;
    }

    public int getFee() {
        return fee;
    }

    public List<AvailableSlotDetails> getAvailableSlots() {
        return availableSlots;
    }

    public void setDoctorName(String doctorName) {
        if (doctorName == null || doctorName.trim().isEmpty()) {
            throw new IllegalArgumentException("Doctor name cannot be null or empty.");
        }
        this.doctorName = doctorName;
    }

    public void setExperience(int experience) {
        if (experience < 0) {
            throw new IllegalArgumentException("Experience cannot be negative.");
        }
        this.experience = experience;
    }

    public void setSpecialization(String specialization) {
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new IllegalArgumentException("Specialization cannot be null or empty.");
        }
        this.specialization = specialization;
    }

    public void setFee(int fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Fee cannot be negative.");
        }
        this.fee = fee;
    }

    public void setAvailableSlots(List<AvailableSlotDetails> availableSlots) {
        if (availableSlots == null || availableSlots.isEmpty()) {
            throw new IllegalArgumentException("Available slots list cannot be null or empty.");
        }
        for (AvailableSlotDetails slot : availableSlots) {
            if (slot == null || slot.getSlotDetails() == null || !slot.getSlotDetails().matches("\\d{1,2}\\.\\d{2}-\\d{1,2}\\.\\d{2}")) {
                throw new IllegalArgumentException("Invalid slot format. Must be like '6.00-6.30'.");
            }
        }
        this.availableSlots = availableSlots;
    }

    @Override
    public String toString() {
        return "DoctorID: " + doctorID + ", Name: " + doctorName + ", Experience: " + experience + ", Specialization: " + specialization + ", Fee: $" + String.format("%.2f", fee / 100.0) + ", Slots: " + availableSlots;
    }
}
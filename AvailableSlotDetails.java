package HospitalManagementApplication;

public class AvailableSlotDetails {
    private String slotDetails;

    public AvailableSlotDetails(String slotDetails) {
        setSlotDetails(slotDetails);
    }

    public String getSlotDetails() {
        return slotDetails;
    }

    public void setSlotDetails(String slotDetails) {
        if (slotDetails == null || !slotDetails.matches("\\d{1,2}\\.\\d{2}-\\d{1,2}\\.\\d{2}")) {
            throw new IllegalArgumentException("Invalid slot format. Must be like '6.00-6.30'.");
        }
        this.slotDetails = slotDetails;
    }

    @Override
    public String toString() {
        return slotDetails;
    }
}
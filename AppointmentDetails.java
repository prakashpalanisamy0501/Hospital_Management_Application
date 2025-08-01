package HospitalManagementApplication;

import java.time.LocalDate;
import java.util.List;

public class AppointmentDetails {
    private static int nextAppointmentId = 501;
    private String appointmentID;
    private String patientID;
    private String doctorID;
    private LocalDate appointmentDate;
    private String appointmentSlot;
    private Status status;
    private int fee;

    public AppointmentDetails(String patientID, String doctorID, LocalDate appointmentDate, String appointmentSlot, Status status, int fee) {
        this.appointmentID = "AID" + nextAppointmentId++;
        setPatientID(patientID);
        setDoctorID(doctorID);
        setAppointmentDate(appointmentDate);
        setAppointmentSlot(appointmentSlot);
        setStatus(status);
        setFee(fee);
    }

    public String getAppointmentID() {
        return appointmentID;
    }

    public String getPatientID() {
        return patientID;
    }

    public String getDoctorID() {
        return doctorID;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public String getAppointmentSlot() {
        return appointmentSlot;
    }

    public Status getStatus() {
        return status;
    }

    public int getFee() {
        return fee;
    }

    public void setPatientID(String patientID) {
        if (patientID == null || !patientID.startsWith("PID")) {
            throw new IllegalArgumentException("Invalid patient ID format.");
        }
        List<PatientDetails> patients = HospitalManagement.getPatients();
        boolean patientExists = patients.stream().anyMatch(p -> p.getPatientID().equals(patientID));
        if (!patientExists) {
            throw new IllegalArgumentException("Patient ID does not exist.");
        }
        this.patientID = patientID;
    }

    public void setDoctorID(String doctorID) {
        if (doctorID == null || !doctorID.startsWith("DID")) {
            throw new IllegalArgumentException("Invalid doctor ID format.");
        }
        List<DoctorDetails> doctors = HospitalManagement.getDoctors();
        boolean doctorExists = doctors.stream().anyMatch(d -> d.getDoctorID().equals(doctorID));
        if (!doctorExists) {
            throw new IllegalArgumentException("Doctor ID does not exist.");
        }
        this.doctorID = doctorID;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        if (appointmentDate == null || appointmentDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Appointment date must be today or in the future.");
        }
        this.appointmentDate = appointmentDate;
    }

    public void setAppointmentSlot(String appointmentSlot) {
        if (appointmentSlot == null || !appointmentSlot.matches("\\d{1,2}\\.\\d{2}-\\d{1,2}\\.\\d{2}")) {
            throw new IllegalArgumentException("Invalid slot format. Must be like '6.00-6.30'.");
        }
        List<DoctorDetails> doctors = HospitalManagement.getDoctors();
        DoctorDetails doctor = doctors.stream().filter(d -> d.getDoctorID().equals(this.doctorID)).findFirst().orElse(null);
        if (doctor == null || !doctor.getAvailableSlots().stream().anyMatch(s -> s.getSlotDetails().equals(appointmentSlot))) {
            throw new IllegalArgumentException("Slot is not available for this doctor.");
        }
        this.appointmentSlot = appointmentSlot;
    }

    public void setStatus(Status status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null.");
        }
        this.status = status;
    }

    public void setFee(int fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Fee cannot be negative.");
        }
        List<DoctorDetails> doctors = HospitalManagement.getDoctors();
        DoctorDetails doctor = doctors.stream().filter(d -> d.getDoctorID().equals(this.doctorID)).findFirst().orElse(null);
        if (doctor == null || doctor.getFee() != fee) {
            throw new IllegalArgumentException("Fee must match the doctor's fee.");
        }
        this.fee = fee;
    }

    @Override
    public String toString() {
        return "AppointmentID: " + appointmentID + ", PatientID: " + patientID + ", DoctorID: " + doctorID + ", Date: " + appointmentDate + ", Slot: " + appointmentSlot + ", Status: " + status + ", Fee: $" + String.format("%.2f", fee / 100.0);
    }
}
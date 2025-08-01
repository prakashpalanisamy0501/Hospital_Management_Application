package HospitalManagementApplication;

public class PatientDetails {
    private static int nextPatientId = 1001;
    private String patientID;
    private String patientName;
    private int age;
    private Gender gender;
    private int walletBalance;

    public PatientDetails(String patientName, int age, Gender gender, int walletBalance) {
        this.patientID = "PID" + nextPatientId++;
        setPatientName(patientName);
        setAge(age);
        setGender(gender);
        setWalletBalance(walletBalance);
    }

    public String getPatientID() {
        return patientID;
    }

    public String getPatientName() {
        return patientName;
    }

    public int getAge() {
        return age;
    }

    public Gender getGender() {
        return gender;
    }

    public int getWalletBalance() {
        return walletBalance;
    }

    public void setPatientName(String patientName) {
        if (patientName == null || patientName.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name cannot be null or empty.");
        }
        this.patientName = patientName;
    }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive.");
        }
        this.age = age;
    }

    public void setGender(Gender gender) {
        if (gender == null) {
            throw new IllegalArgumentException("Gender cannot be null.");
        }
        this.gender = gender;
    }

    public void setWalletBalance(int walletBalance) {
        if (walletBalance < 0) {
            throw new IllegalArgumentException("Wallet balance cannot be negative.");
        }
        this.walletBalance = walletBalance;
    }

    @Override
    public String toString() {
        return "PatientID: " + patientID + ", Name: " + patientName + ", Age: " + age + ", Gender: " + gender + ", Wallet Balance: $" + String.format("%.2f", walletBalance / 100.0);
    }
}
package HospitalManagementApplication;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class HospitalManagement {
    private static List<DoctorDetails> doctors = new ArrayList<>();
    private static List<PatientDetails> patients = new ArrayList<>();
    private static List<AppointmentDetails> appointments = new ArrayList<>();
    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static List<DoctorDetails> getDoctors() {
        return doctors;
    }

    public static List<PatientDetails> getPatients() {
        return patients;
    }

    public static List<AppointmentDetails> getAppointments() {
        return appointments;
    }

    public static void main(String[] args) {
        initializeData();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;
        while (!exit) {
            System.out.println("Main Menu:");
            System.out.println("1. Patient Registration");
            System.out.println("2. Login");
            System.out.println("3. Update Record");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();    
            scanner.nextLine(); 
            switch (choice) {
                case 1:
                    registerPatient(scanner);
                    break;
                case 2:
                    login(scanner);
                    break;
                case 3:
                    updateRecord(scanner);
                    break;
                case 4:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void initializeData() {
        List<AvailableSlotDetails> slots1 = new ArrayList<>();
        slots1.add(new AvailableSlotDetails("6.00-6.30"));
        slots1.add(new AvailableSlotDetails("6.30-7.00"));
        slots1.add(new AvailableSlotDetails("7.00-7.30"));
        slots1.add(new AvailableSlotDetails("7.30-8.00"));
        slots1.add(new AvailableSlotDetails("8.00-8.30"));
        slots1.add(new AvailableSlotDetails("8.30-9.00"));
        DoctorDetails doc1 = new DoctorDetails("John", 20, "General", 20000, slots1);
        doctors.add(doc1);

        List<AvailableSlotDetails> slots2 = new ArrayList<>();
        slots2.add(new AvailableSlotDetails("6.00-6.30"));
        slots2.add(new AvailableSlotDetails("6.30-7.00"));
        slots2.add(new AvailableSlotDetails("7.00-7.30"));
        slots2.add(new AvailableSlotDetails("7.30-8.00"));
        DoctorDetails doc2 = new DoctorDetails("Saravanan", 30, "Heart", 50000, slots2);
        doctors.add(doc2);

        List<AvailableSlotDetails> slots3 = new ArrayList<>();
        slots3.add(new AvailableSlotDetails("7.30-8.00"));
        slots3.add(new AvailableSlotDetails("8.00-8.30"));
        slots3.add(new AvailableSlotDetails("8.30-9.00"));
        DoctorDetails doc3 = new DoctorDetails("Kavi", 40, "Ortho", 10000, slots3);
        doctors.add(doc3);

        PatientDetails pat1 = new PatientDetails("Arun", 45, Gender.MALE, 100000);
        patients.add(pat1);
        PatientDetails pat2 = new PatientDetails("Kumar", 50, Gender.MALE, 50000);
        patients.add(pat2);
        PatientDetails pat3 = new PatientDetails("Malar", 30, Gender.FEMALE, 10000);
        patients.add(pat3);
        PatientDetails pat4 = new PatientDetails("Selvi", 20, Gender.FEMALE, 5000);
        patients.add(pat4);

        AppointmentDetails app1 = new AppointmentDetails(pat1.getPatientID(), doc1.getDoctorID(), LocalDate.parse("28/08/2025", dateFormatter), "6.00-6.30", Status.BOOKED, 20000);
        appointments.add(app1);
        AppointmentDetails app2 = new AppointmentDetails(pat2.getPatientID(), doc2.getDoctorID(), LocalDate.parse("28/08/2025", dateFormatter), "6.30-7.00", Status.BOOKED, 50000);
        appointments.add(app2);
        AppointmentDetails app3 = new AppointmentDetails(pat3.getPatientID(), doc3.getDoctorID(), LocalDate.parse("29/08/2025", dateFormatter), "7.30-8.00", Status.BOOKED, 10000);
        appointments.add(app3);
        AppointmentDetails app4 = new AppointmentDetails(pat1.getPatientID(), doc3.getDoctorID(), LocalDate.parse("29/08/2025", dateFormatter), "8.30-9.00", Status.CANCELLED, 10000);
        appointments.add(app4);
    }

    private static void registerPatient(Scanner scanner) {
        System.out.println("Patient Registration");
        System.out.print("Enter Patient Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Age: ");
        int age;
        try {
            age = scanner.nextInt();
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid age. Please enter a number.");
            scanner.nextLine();
            return;
        }
        System.out.print("Enter Gender (MALE, FEMALE, TRANSGENDER): ");
        String genderStr = scanner.nextLine().toUpperCase();
        System.out.print("Enter Wallet Balance (in dollars, e.g., 100.50): ");
        int balanceCents;
        try {
            double balanceDollars = scanner.nextDouble();
            scanner.nextLine();
            balanceCents = (int) (balanceDollars * 100);
        } catch (Exception e) {
            System.out.println("Invalid balance. Please enter a valid number.");
            scanner.nextLine();
            return;
        }
        try {
            Gender gender = Gender.valueOf(genderStr);
            PatientDetails patient = new PatientDetails(name, age, gender, balanceCents);
            patients.add(patient);
            System.out.println("Registration successful. Your Patient ID is: " + patient.getPatientID());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }

    private static void login(Scanner scanner) {
        System.out.print("Enter Patient ID: ");
        String patientID = scanner.nextLine();
        PatientDetails patient = findPatientByID(patientID);
        if (patient == null) {
            System.out.println("Invalid Patient ID. Please enter a valid one.");
            return;
        }
        boolean logout = false;
        while (!logout) {
            System.out.println("Sub Menu:");
            System.out.println("1. Book Appointment");
            System.out.println("2. Appointment History");
            System.out.println("3. Cancel Appointment");
            System.out.println("4. Wallet Recharge");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }
            switch (choice) {
                case 1:
                    bookAppointment(scanner, patient);
                    break;
                case 2:
                    showAppointmentHistory(patient);
                    break;
                case 3:
                    cancelAppointment(scanner, patient);
                    break;
                case 4:
                    rechargeWallet(scanner, patient);
                    break;
                case 5:
                    logout = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void updateRecord(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("Update Record Menu:");
            System.out.println("1. Update Patient");
            System.out.println("2. Update Doctor");
            System.out.println("3. Update Appointment");
            System.out.println("4. Update Slot");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }
            switch (choice) {
                case 1:
                    updatePatient(scanner);
                    break;
                case 2:
                    updateDoctor(scanner);
                    break;
                case 3:
                    updateAppointment(scanner);
                    break;
                case 4:
                    updateSlot(scanner);
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void updatePatient(Scanner scanner) {
        System.out.print("Enter Patient ID to update: ");
        String patientID = scanner.nextLine();
        PatientDetails patient = findPatientByID(patientID);
        if (patient == null) {
            System.out.println("Invalid Patient ID.");
            return;
        }
        System.out.println("Current Patient Details: " + patient.toString());
        System.out.print("Enter new Patient Name (press enter to skip): ");
        String name = scanner.nextLine();
        if (!name.trim().isEmpty()) {
            try {
                patient.setPatientName(name);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid name: " + e.getMessage());
                return;
            }
        }
        System.out.print("Enter new Age (enter 0 to skip): ");
        try {
            int age = scanner.nextInt();
            scanner.nextLine();
            if (age > 0) {
                patient.setAge(age);
            }
        } catch (Exception e) {
            System.out.println("Invalid age: " + e.getMessage());
            scanner.nextLine();
            return;
        }
        System.out.print("Enter new Gender (SELECT, MALE, FEMALE, TRANSGENDER, press enter to skip): ");
        String genderStr = scanner.nextLine().toUpperCase();
        if (!genderStr.trim().isEmpty()) {
            try {
                Gender gender = Gender.valueOf(genderStr);
                patient.setGender(gender);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid gender: " + e.getMessage());
                return;
            }
        }
        System.out.print("Enter new Wallet Balance (in dollars, e.g., 100.50, enter -1 to skip): ");
        try {
            double balanceDollars = scanner.nextDouble();
            scanner.nextLine();
            if (balanceDollars >= 0) {
                int balanceCents = (int) (balanceDollars * 100);
                patient.setWalletBalance(balanceCents);
            }
        } catch (Exception e) {
            System.out.println("Invalid balance: " + e.getMessage());
            scanner.nextLine();
            return;
        }
        System.out.println("Patient record updated successfully: " + patient.toString());
    }

    private static void updateDoctor(Scanner scanner) {
        System.out.print("Enter Doctor ID to update: ");
        String doctorID = scanner.nextLine();
        DoctorDetails doctor = findDoctorByID(doctorID);
        if (doctor == null) {
            System.out.println("Invalid Doctor ID.");
            return;
        }
        System.out.println("Current Doctor Details: " + doctor.toString());
        System.out.print("Enter new Doctor Name (press enter to skip): ");
        String name = scanner.nextLine();
        if (!name.trim().isEmpty()) {
            try {
                doctor.setDoctorName(name);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid name: " + e.getMessage());
                return;
            }
        }
        System.out.print("Enter new Experience (enter -1 to skip): ");
        try {
            int experience = scanner.nextInt();
            scanner.nextLine();
            if (experience >= 0) {
                doctor.setExperience(experience);
            }
        } catch (Exception e) {
            System.out.println("Invalid experience: " + e.getMessage());
            scanner.nextLine();
            return;
        }
        System.out.print("Enter new Specialization (press enter to skip): ");
        String specialization = scanner.nextLine();
        if (!specialization.trim().isEmpty()) {
            try {
                doctor.setSpecialization(specialization);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid specialization: " + e.getMessage());
                return;
            }
        }
        System.out.print("Enter new Fee (in dollars, e.g., 100.50, enter -1 to skip): ");
        try {
            double feeDollars = scanner.nextDouble();
            scanner.nextLine();
            if (feeDollars >= 0) {
                int feeCents = (int) (feeDollars * 100);
                doctor.setFee(feeCents);
            }
        } catch (Exception e) {
            System.out.println("Invalid fee: " + e.getMessage());
            scanner.nextLine();
            return;
        }
        System.out.print("Do you want to update available slots? (y/n): ");
        String updateSlots = scanner.nextLine();
        if (updateSlots.equalsIgnoreCase("y")) {
            List<AvailableSlotDetails> newSlots = new ArrayList<>();
            System.out.println("Enter slots (format: 6.00-6.30, enter 'done' to finish): ");
            while (true) {
                String slot = scanner.nextLine();
                if (slot.equalsIgnoreCase("done")) {
                    break;
                }
                try {
                    newSlots.add(new AvailableSlotDetails(slot));
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid slot: " + e.getMessage());
                }
            }
            if (!newSlots.isEmpty()) {
                try {
                    doctor.setAvailableSlots(newSlots);
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid slots list: " + e.getMessage());
                    return;
                }
            }
        }
        System.out.println("Doctor record updated successfully: " + doctor.toString());
    }

    private static void updateAppointment(Scanner scanner) {
        System.out.print("Enter Appointment ID to update: ");
        String appointmentID = scanner.nextLine();
        AppointmentDetails appointment = findAppointmentByID(appointmentID);
        if (appointment == null) {
            System.out.println("Invalid Appointment ID.");
            return;
        }
        System.out.println("Current Appointment Details: " + appointment.toString());
        System.out.print("Enter new Patient ID (press enter to skip): ");
        String patientID = scanner.nextLine();
        if (!patientID.trim().isEmpty()) {
            try {
                appointment.setPatientID(patientID);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid patient ID: " + e.getMessage());
                return;
            }
        }
        System.out.print("Enter new Doctor ID (press enter to skip): ");
        String doctorID = scanner.nextLine();
        if (!doctorID.trim().isEmpty()) {
            try {
                appointment.setDoctorID(doctorID);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid doctor ID: " + e.getMessage());
                return;
            }
        }
        System.out.print("Enter new Appointment Date (dd/MM/yyyy, press enter to skip): ");
        String dateStr = scanner.nextLine();
        if (!dateStr.trim().isEmpty()) {
            try {
                LocalDate date = LocalDate.parse(dateStr, dateFormatter);
                appointment.setAppointmentDate(date);
            } catch (Exception e) {
                System.out.println("Invalid date: " + e.getMessage());
                return;
            }
        }
        System.out.print("Enter new Appointment Slot (press enter to skip): ");
        String slot = scanner.nextLine();
        if (!slot.trim().isEmpty()) {
            try {
                appointment.setAppointmentSlot(slot);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid slot: " + e.getMessage());
                return;
            }
        }
        System.out.print("Enter new Status (BOOKED, CANCELLED, press enter to skip): ");
        String statusStr = scanner.nextLine().toUpperCase();
        if (!statusStr.trim().isEmpty()) {
            try {
                Status status = Status.valueOf(statusStr);
                appointment.setStatus(status);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid status: " + e.getMessage());
                return;
            }
        }
        System.out.print("Enter new Fee (in dollars, e.g., 100.50, enter -1 to skip): ");
        try {
            double feeDollars = scanner.nextDouble();
            scanner.nextLine();
            if (feeDollars >= 0) {
                int feeCents = (int) (feeDollars * 100);
                appointment.setFee(feeCents);
            }
        } catch (Exception e) {
            System.out.println("Invalid fee: " + e.getMessage());
            scanner.nextLine();
            return;
        }
        System.out.println("Appointment record updated successfully: " + appointment.toString());
    }

    private static void updateSlot(Scanner scanner) {
        System.out.println("Doctor List:");
        for (DoctorDetails doc : doctors) {
            System.out.println(doc.toString());
        }
        System.out.print("Enter Doctor ID: ");
        String doctorID = scanner.nextLine();
        DoctorDetails doctor = findDoctorByID(doctorID);
        if (doctor == null) {
            System.out.println("Invalid Doctor ID.");
            return;
        }
        System.out.println("Available Slots for " + doctor.getDoctorName() + ":");
        List<AvailableSlotDetails> slots = doctor.getAvailableSlots();
        for (int i = 0; i < slots.size(); i++) {
            System.out.println((i + 1) + ". " + slots.get(i).toString());
        }
        System.out.print("Enter slot number to update: ");
        int slotIndex;
        try {
            slotIndex = scanner.nextInt() - 1;
            scanner.nextLine();
            if (slotIndex < 0 || slotIndex >= slots.size()) {
                System.out.println("Invalid slot number.");
                return;
            }
        } catch (Exception e) {
            System.out.println("Invalid input: " + e.getMessage());
            scanner.nextLine();
            return;
        }
        System.out.print("Enter new Slot (format: 6.00-6.30): ");
        String newSlot = scanner.nextLine();
        try {
            slots.get(slotIndex).setSlotDetails(newSlot);
            System.out.println("Slot updated successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid slot: " + e.getMessage());
        }
    }

    public static PatientDetails findPatientByID(String patientID) {
        for (PatientDetails p : patients) {
            if (p.getPatientID().equals(patientID)) {
                return p;
            }
        }
        return null;
    }

    public static DoctorDetails findDoctorByID(String doctorID) {
        for (DoctorDetails d : doctors) {
            if (d.getDoctorID().equals(doctorID)) {
                return d;
            }
        }
        return null;
    }

    public static AppointmentDetails findAppointmentByID(String appointmentID) {
        for (AppointmentDetails app : appointments) {
            if (app.getAppointmentID().equals(appointmentID)) {
                return app;
            }
        }
        return null;
    }

    private static void bookAppointment(Scanner scanner, PatientDetails patient) {
        System.out.println("Doctor List:");
        for (DoctorDetails doc : doctors) {
            System.out.println(doc.toString());
        }
        System.out.print("Enter Doctor ID: ");
        String doctorID = scanner.nextLine();
        DoctorDetails doctor = findDoctorByID(doctorID);
        if (doctor == null) {
            System.out.println("Invalid Doctor ID.");
            return;
        }
        System.out.print("Enter Appointment Date (dd/MM/yyyy): ");
        String dateStr = scanner.nextLine();
        LocalDate appointmentDate;
        try {
            appointmentDate = LocalDate.parse(dateStr, dateFormatter);
        } catch (Exception e) {
            System.out.println("Invalid date format.");
            return;
        }
        if (appointmentDate.isBefore(LocalDate.now())) {
            System.out.println("Appointment date must be today or in the future.");
            return;
        }
        // Get booked slots for the doctor on the specified date
        List<String> bookedSlots = appointments.stream()
            .filter(app -> app.getDoctorID().equals(doctorID) 
                && app.getAppointmentDate().equals(appointmentDate) 
                && app.getStatus() == Status.BOOKED)
            .map(AppointmentDetails::getAppointmentSlot)
            .collect(Collectors.toList());
        
        // Get available slots that are not booked
        List<AvailableSlotDetails> availableSlots = doctor.getAvailableSlots().stream()
            .filter(slot -> !bookedSlots.contains(slot.getSlotDetails()))
            .collect(Collectors.toList());

        if (availableSlots.isEmpty()) {
            System.out.println("No available slots for this doctor on the selected date.");
            return;
        }

        System.out.println("Available Slots for " + doctor.getDoctorName() + " on " + dateStr + ":");
        for (int i = 0; i < availableSlots.size(); i++) {
            System.out.println((i + 1) + ". " + availableSlots.get(i).getSlotDetails());
        }
        System.out.print("Enter the number of the Appointment Slot: ");
        int slotIndex;
        try {
            slotIndex = scanner.nextInt() - 1;
            scanner.nextLine();
            if (slotIndex < 0 || slotIndex >= availableSlots.size()) {
                System.out.println("Invalid slot number.");
                return;
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.nextLine();
            return;
        }
        String slot = availableSlots.get(slotIndex).getSlotDetails();

        // Check if the patient already booked this slot with this doctor on this date
        for (AppointmentDetails app : appointments) {
            if (app.getPatientID().equals(patient.getPatientID()) && 
                app.getDoctorID().equals(doctorID) && 
                app.getAppointmentDate().equals(appointmentDate) && 
                app.getAppointmentSlot().equals(slot) && 
                app.getStatus() == Status.BOOKED) {
                System.out.println("You have already booked this slot with this doctor.");
                return;
            }
        }
        if (patient.getWalletBalance() < doctor.getFee()) {
            System.out.println("Insufficient wallet balance.");
            return;
        }
        AppointmentDetails appointment = new AppointmentDetails(patient.getPatientID(), doctorID, appointmentDate, slot, Status.BOOKED, doctor.getFee());
        appointments.add(appointment);
        patient.setWalletBalance(patient.getWalletBalance() - doctor.getFee());
        System.out.println("Your appointment is booked. Appointment ID: " + appointment.getAppointmentID());
    }

    private static void showAppointmentHistory(PatientDetails patient) {
        System.out.println("Appointment History:");
        for (AppointmentDetails app : appointments) {
            if (app.getPatientID().equals(patient.getPatientID())) {
                System.out.println(app.toString());
            }
        }
    }

    private static void cancelAppointment(Scanner scanner, PatientDetails patient) {
        LocalDate today = LocalDate.now();
        List<AppointmentDetails> cancelableAppointments = new ArrayList<>();
        for (AppointmentDetails app : appointments) {
            if (app.getPatientID().equals(patient.getPatientID()) && app.getStatus() == Status.BOOKED && app.getAppointmentDate().isAfter(today)) {
                cancelableAppointments.add(app);
            }
        }
        if (cancelableAppointments.isEmpty()) {
            System.out.println("There are no appointments to cancel.");
            return;
        }
        System.out.println("Cancelable Appointments:");
        for (AppointmentDetails app : cancelableAppointments) {
            System.out.println(app.toString());
        }
        System.out.print("Enter Appointment ID to cancel: ");
        String appointmentID = scanner.nextLine();
        AppointmentDetails appointmentToCancel = null;
        for (AppointmentDetails app : cancelableAppointments) {
            if (app.getAppointmentID().equals(appointmentID)) {
                appointmentToCancel = app;
                break;
            }
        }
        if (appointmentToCancel == null) {
            System.out.println("Invalid Appointment ID.");
            return;
        }
        appointmentToCancel.setStatus(Status.CANCELLED);
        patient.setWalletBalance(patient.getWalletBalance() + appointmentToCancel.getFee());
        System.out.println("Appointment ID " + appointmentID + " is cancelled.");
    }

    private static void rechargeWallet(Scanner scanner, PatientDetails patient) {
        System.out.print("Enter amount to recharge (in dollars, e.g., 100.50): ");
        try {
            double amountDollars = scanner.nextDouble();
            scanner.nextLine();
            int amountCents = (int) (amountDollars * 100);
            if (amountCents < 0) {
                throw new IllegalArgumentException("Amount cannot be negative.");
            }
            patient.setWalletBalance(patient.getWalletBalance() + amountCents);
            System.out.println("Wallet recharged successfully. New balance: $" + String.format("%.2f", patient.getWalletBalance() / 100.0));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid amount: Please enter a valid number.");
            scanner.nextLine();
        }
    }
}
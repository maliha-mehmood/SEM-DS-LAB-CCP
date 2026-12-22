import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;

/**
 * Blood Donor Management System
 *
 * Data structures used:
 * 1. ArrayList - stores all donors and donation records.
 * 2. HashMap - indexes donors by blood group.
 * 3. Queue - stores blood requests in FIFO order.
 *
 * Compile: javac BloodDonorManagementSystem.java
 * Run:     java BloodDonorManagementSystem
 */
public class BloodDonorManagementSystem {

    private static final Scanner input = new Scanner(System.in);

    // Main data structures required by the project proposal
    private static final ArrayList<Donor> donors = new ArrayList<>();
    private static final HashMap<String, ArrayList<Donor>> donorsByBloodGroup =
            new HashMap<>();
    private static final Queue<BloodRequest> bloodRequests = new LinkedList<>();
    private static final ArrayList<DonationRecord> donationRecords =
            new ArrayList<>();

    private static int nextDonorId = 1;
    private static int nextRequestId = 1;
    private static int nextDonationId = 1;

    private static final String[] VALID_BLOOD_GROUPS = {
            "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"
    };

    public static void main(String[] args) {
        initializeBloodGroups();

        System.out.println("======================================");
        System.out.println("     BLOOD DONOR MANAGEMENT SYSTEM");
        System.out.println("======================================");

        boolean running = true;

        while (running) {
            displayMenu();
            int choice = readInt("Enter your choice: ", 0, 10);

            switch (choice) {
                case 1:
                    registerDonor();
                    break;
                case 2:
                    viewAllDonors();
                    break;
                case 3:
                    searchDonorsByBloodGroup();
                    break;
                case 4:
                    searchCompatibleDonors();
                    break;
                case 5:
                    updateDonor();
                    break;
                case 6:
                    addBloodRequest();
                    break;
                case 7:
                    viewPendingRequests();
                    break;
                case 8:
                    processNextRequest();
                    break;
                case 9:
                    addDonationRecord();
                    break;
                case 10:
                    viewDonationRecords();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }

        input.close();
    }

    // Create an empty list for every valid blood group.
    private static void initializeBloodGroups() {
        for (String group : VALID_BLOOD_GROUPS) {
            donorsByBloodGroup.put(group, new ArrayList<Donor>());
        }
    }

    private static void displayMenu() {
        System.out.println("\n--------------- MAIN MENU ---------------");
        System.out.println("1.  Register New Donor");
        System.out.println("2.  View All Donors");
        System.out.println("3.  Search Donors by Blood Group");
        System.out.println("4.  Search Potential Compatible Donors");
        System.out.println("5.  Update Donor Information");
        System.out.println("6.  Add Blood Request");
        System.out.println("7.  View Pending Blood Requests");
        System.out.println("8.  Process Next Blood Request (FIFO)");
        System.out.println("9.  Add Donation Record");
        System.out.println("10. View Donation Records");
        System.out.println("0.  Exit");
        System.out.println("-----------------------------------------");
    }

    // -------------------- DONOR REGISTRATION --------------------

    private static void registerDonor() {
        System.out.println("\n--- REGISTER NEW DONOR ---");

        String name = readNonEmptyString("Enter donor name: ");
        int age = readInt("Enter donor age: ", 18, 100);
        String contact = readContactNumber("Enter contact number: ");
        String bloodGroup = readBloodGroup("Enter blood group (A+, A-, B+, B-, AB+, AB-, O+, O-): ");

        Donor donor = new Donor(nextDonorId++, name, age, contact, bloodGroup);

        // Store the donor in the ArrayList.
        donors.add(donor);

        // Also store the donor in the HashMap under their blood group.
        donorsByBloodGroup.get(bloodGroup).add(donor);

        System.out.println("\nDonor registered successfully!");
        System.out.println(donor);
    }

    // -------------------- VIEW DONORS --------------------

    private static void viewAllDonors() {
        System.out.println("\n--- ALL REGISTERED DONORS ---");

        if (donors.isEmpty()) {
            System.out.println("No donors have been registered yet.");
            return;
        }

        for (Donor donor : donors) {
            System.out.println(donor);
        }

        System.out.println("Total donors: " + donors.size());
    }

    // -------------------- SEARCH BY BLOOD GROUP --------------------

    private static void searchDonorsByBloodGroup() {
        System.out.println("\n--- SEARCH DONORS BY BLOOD GROUP ---");
        String bloodGroup = readBloodGroup("Enter required blood group: ");

        // HashMap provides direct access to the selected blood-group list.
        ArrayList<Donor> matchingDonors = donorsByBloodGroup.get(bloodGroup);

        if (matchingDonors == null || matchingDonors.isEmpty()) {
            System.out.println("No donors found with blood group " + bloodGroup + ".");
            return;
        }

        System.out.println("Donors with blood group " + bloodGroup + ":");
        for (Donor donor : matchingDonors) {
            System.out.println(donor);
        }
    }

    // -------------------- COMPATIBLE DONOR SEARCH --------------------

    private static void searchCompatibleDonors() {
        System.out.println("\n--- SEARCH POTENTIAL COMPATIBLE DONORS ---");
        String recipientGroup = readBloodGroup("Enter recipient blood group: ");

        ArrayList<Donor> compatibleDonors = findCompatibleDonors(recipientGroup);

        if (compatibleDonors.isEmpty()) {
            System.out.println("No potential matches are currently registered.");
            return;
        }

        System.out.println("Potential donor matches for recipient group "
                + recipientGroup + ":");

        for (Donor donor : compatibleDonors) {
            System.out.println(donor);
        }

        System.out.println("Potential matches found: " + compatibleDonors.size());
        System.out.println("IMPORTANT: These are preliminary ABO/Rh red-cell matches only.");
        System.out.println("A qualified medical professional and blood-bank testing must");
        System.out.println("confirm actual donor suitability before any transfusion.");
    }

    /*
     * Returns potential red-blood-cell donor matches for a recipient group.
     * This is an educational lookup only, not a medical compatibility decision.
     */
    private static ArrayList<Donor> findCompatibleDonors(String recipientGroup) {
        ArrayList<Donor> matches = new ArrayList<>();

        for (String donorGroup : VALID_BLOOD_GROUPS) {
            if (canDonateRedCellsTo(donorGroup, recipientGroup)) {
                ArrayList<Donor> groupDonors = donorsByBloodGroup.get(donorGroup);
                if (groupDonors != null) {
                    matches.addAll(groupDonors);
                }
            }
        }

        return matches;
    }

    /*
     * Basic ABO/Rh red-cell compatibility lookup:
     * The first argument is the donor group; the second is the recipient group.
     */
    private static boolean canDonateRedCellsTo(String donor, String recipient) {
        switch (recipient) {
            case "O-":
                return donor.equals("O-");
            case "O+":
                return donor.equals("O-") || donor.equals("O+");
            case "A-":
                return donor.equals("O-") || donor.equals("A-");
            case "A+":
                return donor.equals("O-") || donor.equals("O+")
                        || donor.equals("A-") || donor.equals("A+");
            case "B-":
                return donor.equals("O-") || donor.equals("B-");
            case "B+":
                return donor.equals("O-") || donor.equals("O+")
                        || donor.equals("B-") || donor.equals("B+");
            case "AB-":
                return donor.equals("O-") || donor.equals("A-")
                        || donor.equals("B-") || donor.equals("AB-");
            case "AB+":
                return true;
            default:
                return false;
        }
    }

    // -------------------- UPDATE DONOR --------------------

    private static void updateDonor() {
        System.out.println("\n--- UPDATE DONOR INFORMATION ---");
        int id = readInt("Enter donor ID to update: ", 1, Integer.MAX_VALUE);

        Donor donor = findDonorById(id);

        if (donor == null) {
            System.out.println("Donor ID not found.");
            return;
        }

        System.out.println("Current details: " + donor);
        System.out.println("Enter the new details:");

        String newName = readNonEmptyString("New name: ");
        int newAge = readInt("New age: ", 18, 100);
        String newContact = readContactNumber("New contact number: ");
        String newBloodGroup = readBloodGroup("New blood group: ");

        // Remove the donor from the old HashMap list before changing the group.
        donorsByBloodGroup.get(donor.getBloodGroup()).remove(donor);

        donor.setName(newName);
        donor.setAge(newAge);
        donor.setContactNumber(newContact);
        donor.setBloodGroup(newBloodGroup);

        // Add the updated donor to the correct HashMap list.
        donorsByBloodGroup.get(newBloodGroup).add(donor);

        System.out.println("Donor information updated successfully!");
        System.out.println(donor);
    }

    private static Donor findDonorById(int id) {
        for (Donor donor : donors) {
            if (donor.getId() == id) {
                return donor;
            }
        }
        return null;
    }

    // -------------------- BLOOD REQUESTS / QUEUE --------------------

    private static void addBloodRequest() {
        System.out.println("\n--- ADD BLOOD REQUEST ---");

        String patientName = readNonEmptyString("Enter patient name: ");
        String hospital = readNonEmptyString("Enter hospital/clinic name: ");
        String bloodGroup = readBloodGroup("Enter required blood group: ");
        int units = readInt("Enter number of units requested: ", 1, 100);

        BloodRequest request = new BloodRequest(
                nextRequestId++, patientName, hospital, bloodGroup, units
        );

        // Queue.add() places the new request at the end of the queue.
        bloodRequests.add(request);

        System.out.println("Blood request added successfully!");
        System.out.println("Request ID: " + request.getRequestId());
        System.out.println("Requests are processed in FIFO order.");
    }

    private static void viewPendingRequests() {
        System.out.println("\n--- PENDING BLOOD REQUESTS ---");

        if (bloodRequests.isEmpty()) {
            System.out.println("There are no pending blood requests.");
            return;
        }

        // Iterating over the queue displays requests without removing them.
        for (BloodRequest request : bloodRequests) {
            System.out.println(request);
        }

        System.out.println("Total pending requests: " + bloodRequests.size());
    }

    private static void processNextRequest() {
        System.out.println("\n--- PROCESS NEXT BLOOD REQUEST ---");

        if (bloodRequests.isEmpty()) {
            System.out.println("No blood requests are waiting.");
            return;
        }

        // peek() checks the oldest request without removing it.
        BloodRequest nextRequest = bloodRequests.peek();

        System.out.println("Oldest request in the queue:");
        System.out.println(nextRequest);

        ArrayList<Donor> matches =
                findCompatibleDonors(nextRequest.getBloodGroup());

        if (matches.isEmpty()) {
            System.out.println("No potential donor matches are registered.");
            System.out.println("The request will remain pending.");
            return;
        }

        System.out.println("Potential donor matches:");
        for (Donor donor : matches) {
            System.out.println(donor);
        }

        System.out.println("Potential matches: " + matches.size());
        System.out.println("This does not confirm donor eligibility or blood availability.");
        System.out.println("A blood bank/qualified medical professional must verify suitability.");

        String confirmation = readYesNo(
                "Remove this request from the queue as processed for review? (Y/N): "
        );

        if (confirmation.equals("Y")) {
            // poll() removes the oldest request: FIFO behaviour.
            BloodRequest processed = bloodRequests.poll();
            System.out.println("Request #" + processed.getRequestId()
                    + " has been removed from the pending queue.");
        } else {
            System.out.println("Request remains in the queue.");
        }
    }

    // -------------------- DONATION RECORDS --------------------

    private static void addDonationRecord() {
        System.out.println("\n--- ADD DONATION RECORD ---");

        int donorId = readInt("Enter donor ID: ", 1, Integer.MAX_VALUE);
        Donor donor = findDonorById(donorId);

        if (donor == null) {
            System.out.println("Donor ID not found. Register the donor first.");
            return;
        }

        int units = readInt("Enter donated units (positive number): ", 1, 100);
        String notes = readNonEmptyString("Enter donation notes: ");

        DonationRecord record = new DonationRecord(
                nextDonationId++,
                donor.getId(),
                donor.getName(),
                donor.getBloodGroup(),
                units,
                LocalDate.now(),
                notes
        );

        donationRecords.add(record);

        System.out.println("Donation record added successfully!");
        System.out.println(record);
    }

    private static void viewDonationRecords() {
        System.out.println("\n--- DONATION HISTORY ---");

        if (donationRecords.isEmpty()) {
            System.out.println("No donation records are available.");
            return;
        }

        for (DonationRecord record : donationRecords) {
            System.out.println(record);
        }

        System.out.println("Total donation records: " + donationRecords.size());
    }

    // -------------------- INPUT VALIDATION --------------------

    private static String readNonEmptyString(String message) {
        while (true) {
            System.out.print(message);
            String value = input.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be empty. Please try again.");
        }
    }

    private static int readInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            String value = input.nextLine().trim();

            try {
                int number = Integer.parseInt(value);

                if (number >= min && number <= max) {
                    return number;
                }

                System.out.println("Please enter a number between "
                        + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static String readBloodGroup(String message) {
        while (true) {
            System.out.print(message);
            String group = input.nextLine().trim().toUpperCase();

            for (String validGroup : VALID_BLOOD_GROUPS) {
                if (validGroup.equals(group)) {
                    return group;
                }
            }

            System.out.println("Invalid blood group. Use A+, A-, B+, B-, "
                    + "AB+, AB-, O+ or O-.");
        }
    }

    private static String readContactNumber(String message) {
        while (true) {
            System.out.print(message);
            String contact = input.nextLine().trim();

            // Accepts an optional leading + and 7 to 15 digits.
            if (contact.matches("\\+?[0-9]{7,15}")) {
                return contact;
            }

            System.out.println("Enter a valid contact number (7 to 15 digits, "
                    + "optional leading +).");
        }
    }

    private static String readYesNo(String message) {
        while (true) {
            System.out.print(message);
            String answer = input.nextLine().trim().toUpperCase();

            if (answer.equals("Y") || answer.equals("N")) {
                return answer;
            }

            System.out.println("Please enter Y or N.");
        }
    }

    // ==================== OOP CLASSES ====================

    // Donor class stores the information of one blood donor.
    static class Donor {
        private final int id;
        private String name;
        private int age;
        private String contactNumber;
        private String bloodGroup;

        public Donor(int id, String name, int age,
                     String contactNumber, String bloodGroup) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.contactNumber = contactNumber;
            this.bloodGroup = bloodGroup;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public String getContactNumber() {
            return contactNumber;
        }

        public String getBloodGroup() {
            return bloodGroup;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public void setContactNumber(String contactNumber) {
            this.contactNumber = contactNumber;
        }

        public void setBloodGroup(String bloodGroup) {
            this.bloodGroup = bloodGroup;
        }

        @Override
        public String toString() {
            return "Donor ID: " + id
                    + " | Name: " + name
                    + " | Age: " + age
                    + " | Contact: " + contactNumber
                    + " | Blood Group: " + bloodGroup;
        }
    }

    // BloodRequest class stores one patient's blood request.
    static class BloodRequest {
        private final int requestId;
        private final String patientName;
        private final String hospital;
        private final String bloodGroup;
        private final int units;

        public BloodRequest(int requestId, String patientName,
                            String hospital, String bloodGroup, int units) {
            this.requestId = requestId;
            this.patientName = patientName;
            this.hospital = hospital;
            this.bloodGroup = bloodGroup;
            this.units = units;
        }

        public int getRequestId() {
            return requestId;
        }

        public String getBloodGroup() {
            return bloodGroup;
        }

        @Override
        public String toString() {
            return "Request ID: " + requestId
                    + " | Patient: " + patientName
                    + " | Hospital: " + hospital
                    + " | Required Group: " + bloodGroup
                    + " | Units: " + units;
        }
    }

    // DonationRecord class stores the history of a donor's donation.
    static class DonationRecord {
        private final int donationId;
        private final int donorId;
        private final String donorName;
        private final String bloodGroup;
        private final int units;
        private final LocalDate donationDate;
        private final String notes;

        public DonationRecord(int donationId, int donorId, String donorName,
                              String bloodGroup, int units,
                              LocalDate donationDate, String notes) {
            this.donationId = donationId;
            this.donorId = donorId;
            this.donorName = donorName;
            this.bloodGroup = bloodGroup;
            this.units = units;
            this.donationDate = donationDate;
            this.notes = notes;
        }

        @Override
        public String toString() {
            return "Donation ID: " + donationId
                    + " | Donor ID: " + donorId
                    + " | Donor: " + donorName
                    + " | Blood Group: " + bloodGroup
                    + " | Units: " + units
                    + " | Date: " + donationDate
                    + " | Notes: " + notes;
        }
    }
}

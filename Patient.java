// 660610808 Kamonsak Maneewong

public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthYear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group (e.g., A, B, AB, O)
    private String phoneNumber; // patient's contact phone number

    // 5-parameter constructor (Constructor Chaining -> calls 7-parameter constructor with default values)
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    // 7-parameter constructor with full field validation
    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        // Validate id (must be positive; default to 0 if invalid)
        if (id > 0) {
            this.id = id;
        } else {
            this.id = 0;
        }

        // Validate name (must not be null or empty; default to "Unknown")
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        } else {
            this.name = "Unknown";
        }

        // Validate birthYear (reasonable range: 1900-2026; default to 2000)
        if (birthYear >= 1900 && birthYear <= 2026) {
            this.birthYear = birthYear;
        } else {
            this.birthYear = 2000;
        }

        // Validate height (reasonable range: 30.0-300.0 cm; default to 170.0 cm)
        if (height >= 30.0 && height <= 300.0) {
            this.height = height;
        } else {
            this.height = 170.0;
        }

        // Validate weight (reasonable range: 0.5-500.0 kg; default to 60.0 kg)
        if (weight >= 0.5 && weight <= 500.0) {
            this.weight = weight;
        } else {
            this.weight = 60.0;
        }

        // Validate bloodGroup (accepts A, B, AB, O with optional +/-; default to "Unknown")
        if (bloodGroup != null && bloodGroup.trim().toUpperCase().matches("^(A|B|AB|O)[+-]?$")) {
            this.bloodGroup = bloodGroup.trim().toUpperCase();
        } else {
            this.bloodGroup = "Unknown";
        }

        // Validate phoneNumber (must contain valid phone characters; default to "Unknown")
        if (phoneNumber != null && phoneNumber.trim().matches("^[0-9+\\-\\s()]{7,20}$")) {
            this.phoneNumber = phoneNumber.trim();
        } else {
            this.phoneNumber = "Unknown";
        }
    }

    // Getter methods
    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getBirthYear() {
        return this.birthYear;
    }

    public double getHeight() {
        return this.height;
    }

    public double getWeight() {
        return this.weight;
    }

    public String getBloodGroup() {
        return this.bloodGroup;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    // Calculate age based on currentYear
    public int getAge(int currentYear) {
        if (currentYear < 2000 || currentYear < this.birthYear) {
            return -1;
        }
        return currentYear - this.birthYear;
    }

    // Calculate BMI: weight (kg) / (height (m))^2
    public double getBMI() {
        if (this.height <= 0 || this.weight <= 0) {
            return 0.0;
        }
        double heightInMeters = this.height / 100.0;
        return this.weight / (heightInMeters * heightInMeters);
    }

    // Return formatted patient details
    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber;
    }
}
// 660610808 Kamonsak Maneewong

public class Lab03 {
    public static void main(String[] args) {
        int currentYear = 2026;

        // Test 7-parameter constructor (Example Usage from assignment)
        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println(patient.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n%n", patient.getBMI());

        // Test 5-parameter constructor (Constructor Chaining)
        Patient patient2 = new Patient(1002, "Jane Smith", 1995, 162.0, 54.0);
        System.out.println(patient2.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n%n", patient2.getBMI());

        // Test invalid fields
        Patient invalidPt = new Patient(1003, "Joe Dohn", 1990, -160.0, -65.0, "XYZ", "abc");
        System.out.println(invalidPt.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", invalidPt.getBMI());
    }
}
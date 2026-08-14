package day3;

//Custom Exception
class InvalidPatientException extends Exception {

 public InvalidPatientException(String message) {
     super(message);
 }
}

//Abstract Parent Class
abstract class Patient {

 // Encapsulation
 private String patientId;
 private String patientName;
 private int age;
 private double consultationFee;

 // Constructor
 public Patient(String patientId, String patientName,
                int age, double consultationFee)
         throws InvalidPatientException {

     if (age <= 0) {
         throw new InvalidPatientException(
                 "Age must be greater than zero."
         );
     }

     if (consultationFee <= 0) {
         throw new InvalidPatientException(
                 "Consultation fee must be greater than zero."
         );
     }

     this.patientId = patientId;
     this.patientName = patientName;
     this.age = age;
     this.consultationFee = consultationFee;
 }

 // Getters
 public String getPatientId() {
     return patientId;
 }

 public String getPatientName() {
     return patientName;
 }

 public int getAge() {
     return age;
 }

 public double getConsultationFee() {
     return consultationFee;
 }

 // Abstract method
 public abstract double calculateBill();
}

//General Patient
class GeneralPatient extends Patient {

 public GeneralPatient(String patientId, String patientName,
                       int age, double consultationFee)
         throws InvalidPatientException {

     super(patientId, patientName, age, consultationFee);
 }

 @Override
 public double calculateBill() {
     return getConsultationFee();
 }
}

//Emergency Patient
class EmergencyPatient extends Patient {

 public EmergencyPatient(String patientId, String patientName,
                         int age, double consultationFee)
         throws InvalidPatientException {

     super(patientId, patientName, age, consultationFee);
 }

 @Override
 public double calculateBill() {
     return getConsultationFee()
             + (getConsultationFee() * 0.30);
 }
}

//Insurance Patient
class InsurancePatient extends Patient {

 public InsurancePatient(String patientId, String patientName,
                         int age, double consultationFee)
         throws InvalidPatientException {

     super(patientId, patientName, age, consultationFee);
 }

 @Override
 public double calculateBill() {
     return getConsultationFee()
             - (getConsultationFee() * 0.20);
 }
}

//Main Class
public class HospitalPatientSystem {

 public static void main(String[] args) {

     try {

         // Parent references -> Child objects
         Patient patient1 =
                 new GeneralPatient(
                         "P101",
                         "Dharanish",
                         21,
                         500
                 );

         Patient patient2 =
                 new EmergencyPatient(
                         "P102",
                         "Arun",
                         35,
                         1000
                 );

         Patient patient3 =
                 new InsurancePatient(
                         "P103",
                         "Kumar",
                         45,
                         2000
                 );

         displayPatient(patient1);
         displayPatient(patient2);
         displayPatient(patient3);

         // Invalid patient test
         try {

             Patient invalidPatient =
                     new GeneralPatient(
                             "P999",
                             "Invalid Patient",
                             0,
                             500
                     );

         } catch (InvalidPatientException e) {

             System.out.println("\nInvalid Patient Error: "
                     + e.getMessage());
         }

     } catch (InvalidPatientException e) {

         System.out.println("Patient Error: "
                 + e.getMessage());

     } finally {

         System.out.println(
                 "\nPatient billing process completed."
         );
     }
 }

 // Display patient details
 public static void displayPatient(Patient patient) {

     System.out.println("\n==============================");

     System.out.println("Patient ID: "
             + patient.getPatientId());

     System.out.println("Patient Name: "
             + patient.getPatientName());

     System.out.println("Age: "
             + patient.getAge());

     System.out.println("Consultation Fee: Rs."
             + patient.getConsultationFee());

     System.out.println("Final Bill: Rs."
             + patient.calculateBill());

     System.out.println("==============================");
 }
}

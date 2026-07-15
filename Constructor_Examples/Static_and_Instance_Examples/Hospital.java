/*
 Question 9 (revised):
Create a class called Hospital with:

An instance field patientName (String)
An instance field disease (String)
A static field hospitalName (String), set to "City Care Hospital"
A static field totalPatients (int), starts at 0

Write a constructor that takes patientName and disease, sets both fields, and increments totalPatients by 1.
Write an instance method showPatientDetails() that prints the patient's name and disease.
Write a static method showHospitalInfo() that prints the hospital name and total patient count.
Write another static method resetPatientCount() that sets totalPatients back to 0 (no print needed, just resets the value).

In main, create three Hospital objects, call showPatientDetails() on each, call showHospitalInfo(), then call resetPatientCount(), then call showHospitalInfo() again to confirm the count is now 0. 
*/

public class Hospital {
	
	String patientName;
	String disease;
	static String hospitalName = "City Care Hospital";
	static int totalPatients = 0;
	
	public Hospital(String patientName, String disease) {
		this.patientName = patientName;
		this.disease = disease;
		totalPatients = totalPatients + 1;
	}
	
	public void showPatientDetails(){
	System.out.println("The Patient Name is: " + patientName + ", Patient disease is: " + disease); 
	}
	
	public static void showHospitalInfo(){
	System.out.println("Hospital Name is: " + hospitalName + ", Total Number patients admitted are: " + totalPatients);
	}
	
	public static void resetPatientCount(){
	totalPatients = 0;
	}
	
	public static void main(String []args) {
	Hospital h1 = new Hospital("John", "Fever");
	Hospital h2 = new Hospital("Priya", "Diabetes");
	Hospital h3 = new Hospital("Ahmed", "Fever");
	
	h1.showPatientDetails();
	h2.showPatientDetails();
	h3.showPatientDetails();
	
	Hospital.showHospitalInfo();
	
	Hospital.resetPatientCount();
	
	Hospital.showHospitalInfo();
	}
}
class Reception{
public static void book(String patientName, String symptom,String email,long mobile){
	System.out.println("reception has check Appointment");
Hospital.bookAppointment(patientName,symptom);
}}
class Hospital{
 static String hospitalName;
 static String location;
 static int noOfBeds; 
 static int hospitalID;
 static String hospitaltype;
 static long contactNumber;
 static int numberofDoctors;
 static int departments;

public static boolean createHospitalDetails(String hName,String Address,int beds,int hId,String htype,long phone,int doctors,int dept){
boolean isemergencyService=false;
hospitalName=hName;
location=Address;
noOfBeds=beds;
hospitalID=hId;
hospitaltype=htype;
contactNumber=phone;
numberofDoctors=doctors;
departments=dept;
isemergencyService=true;
return isemergencyService;
 }
public static void getHospitalDetails(){
System.out.println("the hospitalName is "+hospitalName);
System.out.println("the location is "+location);
System.out.println("the noOfBeds is "+noOfBeds);
System.out.println("the hospitalID is "+hospitalID);
System.out.println("the hospitaltype is "+hospitaltype);
System.out.println("the contactNumber is "+contactNumber);
System.out.println("the numberofDoctors is "+numberofDoctors);
System.out.println("the departments is "+departments);

}
}
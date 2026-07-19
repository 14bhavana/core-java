class AmusementPark {

static String parkName;
static String location;
static int parkID;
static int noOfEmployees;
static int noOfRides;
static int noOfVisitors;
static long contactNumber;
static int rating;


public static boolean createAmusementParkinfo(String name,String loc,int id,int emp,int rides,int visitors,long phone,int rate){

boolean isCreated=false;

boolean isParkName=false;
boolean isLocation=false;
boolean isParkID=false;
boolean isNoOfEmployees=false;
boolean isNoOfRides=false;
boolean isNoOfVisitors=false;
boolean isContactNumber=false;
boolean isRating=false;


if(name!=null){
parkName=name;
isParkName=true;
}else{
System.out.println("InvalidParkName");
}


if(loc!=null){
location=loc;
isLocation=true;
}else{
System.out.println("InvalidLocation");
}


if(id>0){
parkID=id;
isParkID=true;
}else{
System.out.println("InvalidParkID");
}


if(emp>0){
noOfEmployees=emp;
isNoOfEmployees=true;
}else{
System.out.println("InvalidNoOfEmployees");
}


if(rides>0){
noOfRides=rides;
isNoOfRides=true;
}else{
System.out.println("InvalidNoOfRides");
}


if(visitors>0){
noOfVisitors=visitors;
isNoOfVisitors=true;
}else{
System.out.println("InvalidNoOfVisitors");
}


if(phone!=0){
contactNumber=phone;
isContactNumber=true;
}else{
System.out.println("InvalidContactNumber");
}


if(rate>0){
rating=rate;
isRating=true;
}else{
System.out.println("InvalidRating");
}


if(isParkName==true && isLocation==true && isParkID==true && isNoOfEmployees==true && isNoOfRides==true && isNoOfVisitors==true && isContactNumber==true && isRating==true){

isCreated=true;

}


return isCreated;

}



public static void getAmusementParkinfo(){

System.out.println("the parkName is "+parkName);
System.out.println("the location is "+location);
System.out.println("the parkID is "+parkID);
System.out.println("the noOfEmployees is "+noOfEmployees);
System.out.println("the noOfRides is "+noOfRides);
System.out.println("the noOfVisitors is "+noOfVisitors);
System.out.println("the contactNumber is "+contactNumber);
System.out.println("the rating is "+rating);

}

}
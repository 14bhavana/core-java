class Showroom {

static String showroomName;
static String location;
static int showroomID;
static int noOfEmployees;
static int noOfVehicles;
static int noOfBrands;
static long contactNumber;
static int rating;


public static boolean createShowroominfo(String name,String loc,int id,int emp,int vehicles,int brands,long phone,int rate){

boolean isCreated=false;

boolean isShowroomName=false;
boolean isLocation=false;
boolean isShowroomID=false;
boolean isNoOfEmployees=false;
boolean isNoOfVehicles=false;
boolean isNoOfBrands=false;
boolean isContactNumber=false;
boolean isRating=false;


if(name!=null){
showroomName=name;
isShowroomName=true;
}else{
System.out.println("InvalidShowroomName");
}


if(loc!=null){
location=loc;
isLocation=true;
}else{
System.out.println("InvalidLocation");
}


if(id>0){
showroomID=id;
isShowroomID=true;
}else{
System.out.println("InvalidShowroomID");
}


if(emp>0){
noOfEmployees=emp;
isNoOfEmployees=true;
}else{
System.out.println("InvalidNoOfEmployees");
}


if(vehicles>0){
noOfVehicles=vehicles;
isNoOfVehicles=true;
}else{
System.out.println("InvalidNoOfVehicles");
}


if(brands>0){
noOfBrands=brands;
isNoOfBrands=true;
}else{
System.out.println("InvalidNoOfBrands");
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


if(isShowroomName==true && isLocation==true && isShowroomID==true && isNoOfEmployees==true && isNoOfVehicles==true && isNoOfBrands==true && isContactNumber==true && isRating==true){

isCreated=true;

}


return isCreated;

}



public static void getShowroominfo(){

System.out.println("the showroomName is "+showroomName);
System.out.println("the location is "+location);
System.out.println("the showroomID is "+showroomID);
System.out.println("the noOfEmployees is "+noOfEmployees);
System.out.println("the noOfVehicles is "+noOfVehicles);
System.out.println("the noOfBrands is "+noOfBrands);
System.out.println("the contactNumber is "+contactNumber);
System.out.println("the rating is "+rating);

}

}
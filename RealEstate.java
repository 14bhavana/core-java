class RealEstate {

static String propertyName;
static String location;
static int propertyID;
static int noOfEmployees;
static int noOfProperties;
static int noOfFloors;
static long contactNumber;
static int rating;


public static boolean createRealEstateinfo(String name,String loc,int id,int emp,int properties,int floors,long phone,int rate){

boolean isCreated=false;

boolean isPropertyName=false;
boolean isLocation=false;
boolean isPropertyID=false;
boolean isNoOfEmployees=false;
boolean isNoOfProperties=false;
boolean isNoOfFloors=false;
boolean isContactNumber=false;
boolean isRating=false;


if(name!=null){
propertyName=name;
isPropertyName=true;
}else{
System.out.println("InvalidPropertyName");
}


if(loc!=null){
location=loc;
isLocation=true;
}else{
System.out.println("InvalidLocation");
}


if(id>0){
propertyID=id;
isPropertyID=true;
}else{
System.out.println("InvalidPropertyID");
}


if(emp>0){
noOfEmployees=emp;
isNoOfEmployees=true;
}else{
System.out.println("InvalidNoOfEmployees");
}


if(properties>0){
noOfProperties=properties;
isNoOfProperties=true;
}else{
System.out.println("InvalidNoOfProperties");
}


if(floors>0){
noOfFloors=floors;
isNoOfFloors=true;
}else{
System.out.println("InvalidNoOfFloors");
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


if(isPropertyName==true && isLocation==true && isPropertyID==true && isNoOfEmployees==true && isNoOfProperties==true && isNoOfFloors==true && isContactNumber==true && isRating==true){

isCreated=true;

}

return isCreated;

}

public static void getRealEstateinfo(){

System.out.println("the propertyName is "+propertyName);
System.out.println("the location is "+location);
System.out.println("the propertyID is "+propertyID);
System.out.println("the noOfEmployees is "+noOfEmployees);
System.out.println("the noOfProperties is "+noOfProperties);
System.out.println("the noOfFloors is "+noOfFloors);
System.out.println("the contactNumber is "+contactNumber);
System.out.println("the rating is "+rating);

}

}
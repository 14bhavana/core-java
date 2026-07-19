class RailwayStation {

static String stationName;
static String location;
static int stationID;
static int noOfPlatforms;
static int noOfEmployees;
static int noOfTrains;
static long contactNumber;
static int rating;


public static boolean createRailwayStationInfo(String name, String loc, int id,
int platforms, int employees, int trains, long phone, int rate){

boolean isCreated=false;

boolean isStationName=false;
boolean isLocation=false;
boolean isStationID=false;
boolean isNoOfPlatforms=false;
boolean isNoOfEmployees=false;
boolean isNoOfTrains=false;
boolean isContactNumber=false;
boolean isRating=false;


if(name!=null){
stationName=name;
isStationName=true;
}else{
System.out.println("InvalidStationName");
}


if(loc!=null){
location=loc;
isLocation=true;
}else{
System.out.println("InvalidLocation");
}


if(id>0){
stationID=id;
isStationID=true;
}else{
System.out.println("InvalidStationID");
}


if(platforms>0){
noOfPlatforms=platforms;
isNoOfPlatforms=true;
}else{
System.out.println("InvalidNoOfPlatforms");
}


if(employees>0){
noOfEmployees=employees;
isNoOfEmployees=true;
}else{
System.out.println("InvalidNoOfEmployees");
}


if(trains>0){
noOfTrains=trains;
isNoOfTrains=true;
}else{
System.out.println("InvalidNoOfTrains");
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


if(isStationName==true && isLocation==true && isStationID==true && isNoOfPlatforms==true && isNoOfEmployees==true && isNoOfTrains==true && isContactNumber==true && isRating==true){

isCreated=true;

}

return isCreated;

}

public static void getRailwayStationInfo(){

System.out.println("the stationName is "+stationName);
System.out.println("the location is "+location);
System.out.println("the stationID is "+stationID);
System.out.println("the noOfPlatforms is "+noOfPlatforms);
System.out.println("the noOfEmployees is "+noOfEmployees);
System.out.println("the noOfTrains is "+noOfTrains);
System.out.println("the contactNumber is "+contactNumber);
System.out.println("the rating is "+rating);

}

}
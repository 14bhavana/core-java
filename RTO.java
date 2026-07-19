class RTO{

static String rtoName;
static String location;
static int rtoID;
static int noOfEmployees;
static int noOfVehiclesRegistered;
static int establishedYear;
static long contactNumber;
static String rtoCode;


public static boolean createRTOinfo(String name,String loc,int id,int emp,int vehicles,int year,long phone,String code){

boolean isCreated=false;

boolean isRtoName=false;
boolean isLocation=false;
boolean isRtoID=false;
boolean isNoOfEmployees=false;
boolean isNoOfVehiclesRegistered=false;
boolean isEstablishedYear=false;
boolean isContactNumber=false;
boolean isRtoCode=false;


if(name!=null){
rtoName=name;
isRtoName=true;
}else{
System.out.println("InvalidRtoName");
}


if(loc!=null){
location=loc;
isLocation=true;
}else{
System.out.println("InvalidLocation");
}


if(id>0){
rtoID=id;
isRtoID=true;
}else{
System.out.println("InvalidRtoID");
}


if(emp>0){
noOfEmployees=emp;
isNoOfEmployees=true;
}else{
System.out.println("InvalidNoOfEmployees");
}


if(vehicles>0){
noOfVehiclesRegistered=vehicles;
isNoOfVehiclesRegistered=true;
}else{
System.out.println("InvalidNoOfVehiclesRegistered");
}


if(year>0){
establishedYear=year;
isEstablishedYear=true;
}else{
System.out.println("InvalidEstablishedYear");
}


if(phone!=0){
contactNumber=phone;
isContactNumber=true;
}else{
System.out.println("InvalidContactNumber");
}


if(code!=null){
rtoCode=code;
isRtoCode=true;
}else{
System.out.println("InvalidRtoCode");
}


if(isRtoName==true && isLocation==true && isRtoID==true && isNoOfEmployees==true && isNoOfVehiclesRegistered==true && isEstablishedYear==true && isContactNumber==true && isRtoCode==true){

isCreated=true;

}


return isCreated;

}



public static void getRTOinfo(){

System.out.println("the rtoName is "+rtoName);
System.out.println("the location is "+location);
System.out.println("the rtoID is "+rtoID);
System.out.println("the noOfEmployees is "+noOfEmployees);
System.out.println("the noOfVehiclesRegistered is "+noOfVehiclesRegistered);
System.out.println("the establishedYear is "+establishedYear);
System.out.println("the contactNumber is "+contactNumber);
System.out.println("the rtoCode is "+rtoCode);

}

}
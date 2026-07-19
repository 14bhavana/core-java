class VRLLogistics{

static String companyName;
static String location;
static int companyID;
static int noOfVehicles;
static int noOfDrivers;
static int noOfBranches;
static long contactNumber;
static int noOfEmployees;

public static boolean createVRLLogisticsinfo(String cName,String add,int cId,int vehicles,int drivers,int branches,long phone,int employees){

boolean isCreated=false;

boolean isCompanyName=false;
boolean isLocation=false;
boolean isCompanyID=false;
boolean isNoOfVehicles=false;
boolean isNoOfDrivers=false;
boolean isNoOfBranches=false;
boolean isContactNumber=false;
boolean isNoOfEmployees=false;


if(cName!=null){
companyName=cName;
isCompanyName=true;
}else{
System.out.println("InvalidCompanyName");
}


if(add!=null){
location=add;
isLocation=true;
}else{
System.out.println("InvalidLocation");
}


if(cId>0){
companyID=cId;
isCompanyID=true;
}else{
System.out.println("InvalidCompanyID");
}


if(vehicles>0){
noOfVehicles=vehicles;
isNoOfVehicles=true;
}else{
System.out.println("InvalidNoOfVehicles");
}


if(drivers>0){
noOfDrivers=drivers;
isNoOfDrivers=true;
}else{
System.out.println("InvalidNoOfDrivers");
}


if(branches>0){
noOfBranches=branches;
isNoOfBranches=true;
}else{
System.out.println("InvalidNoOfBranches");
}


if(phone!=0){
contactNumber=phone;
isContactNumber=true;
}else{
System.out.println("InvalidContactNumber");
}


if(employees>0){
noOfEmployees=employees;
isNoOfEmployees=true;
}else{
System.out.println("InvalidNoOfEmployees");
}



if(isCompanyName==true && isLocation==true && isCompanyID==true && isNoOfVehicles==true && isNoOfDrivers==true && isNoOfBranches==true && isContactNumber==true &&
isNoOfEmployees==true){

isCreated=true;

}
return isCreated;

}

public static void getVRLLogisticsinfo(){

System.out.println("the companyName is"+companyName);
System.out.println("the location is"+location);
System.out.println("the companyID is"+companyID);
System.out.println("the noOfVehicles is"+noOfVehicles);
System.out.println("the noOfDrivers is"+noOfDrivers);
System.out.println("the noOfBranches is"+noOfBranches);
System.out.println("the contactNumber is"+contactNumber);
System.out.println("the noOfEmployees is"+noOfEmployees);

}

}
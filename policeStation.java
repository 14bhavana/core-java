class PoliceStation{

static String policeStationName;
static String location;
static int policeStationID;
static int noOfPoliceOfficers;
static int noOfRooms;
static int noOfVehicles;
static long contactNumber;
static int noOfCases;
static String stationType;
static boolean emergencyServiceAvailable;


public static boolean createPoliceStationinfo(String pName,String add,int pId,int officers,int rooms,int vehicles,long phone,int cases,String type,boolean emergency){

boolean iscreated=false;

boolean ispoliceStationName=false;
boolean islocation=false;
boolean ispoliceStationID=false;
boolean isnoOfPoliceOfficers=false;
boolean isnoOfRooms=false;
boolean isnoOfVehicles=false;
boolean iscontactNumber=false;
boolean isnoOfCases=false;
boolean isstationType=false;
boolean isemergencyServiceAvailable=false;


if(pName!=null){
policeStationName=pName;
ispoliceStationName=true;
}
else{
System.out.println("InvalidpoliceStationName");
}


if(add!=null){
location=add;
islocation=true;
}
else{
System.out.println("Invalidlocation");
}


if(pId>0){
policeStationID=pId;
ispoliceStationID=true;
}
else{
System.out.println("InvalidpoliceStationID");
}


if(officers>0){
noOfPoliceOfficers=officers;
isnoOfPoliceOfficers=true;
}
else{
System.out.println("InvalidnoOfPoliceOfficers");
}


if(rooms>0){
noOfRooms=rooms;
isnoOfRooms=true;
}
else{
System.out.println("InvalidnoOfRooms");
}


if(vehicles>0){
noOfVehicles=vehicles;
isnoOfVehicles=true;
}
else{
System.out.println("InvalidnoOfVehicles");
}


if(phone!=0){
contactNumber=phone;
iscontactNumber=true;
}
else{
System.out.println("InvalidcontactNumber");
}


if(cases>=0){
noOfCases=cases;
isnoOfCases=true;
}
else{
System.out.println("InvalidnoOfCases");
}


if(type!=null){
stationType=type;
isstationType=true;
}
else{
System.out.println("InvalidstationType");
}


emergencyServiceAvailable=emergency;
isemergencyServiceAvailable=true;


if(ispoliceStationName==true && islocation==true && ispoliceStationID==true && isnoOfPoliceOfficers==true && isnoOfRooms==true && isnoOfVehicles==true && iscontactNumber==true && isnoOfCases==true && isstationType==true && isemergencyServiceAvailable==true){

iscreated=true;
}


return iscreated;

}


public static void getPoliceStationinfo(){

System.out.println("the policeStation Name is "+policeStationName);
System.out.println("the location is "+location);
System.out.println("the policeStationID is "+policeStationID);
System.out.println("the noOfPoliceOfficers is "+noOfPoliceOfficers);
System.out.println("the noOfRooms is "+noOfRooms);
System.out.println("the noOfVehicles is "+noOfVehicles);
System.out.println("the contactNumber is "+contactNumber);
System.out.println("the noOfCases is "+noOfCases);
System.out.println("the stationType is "+stationType);
System.out.println("the emergencyServiceAvailable is "+emergencyServiceAvailable);

}

}
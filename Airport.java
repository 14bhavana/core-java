class Airport{
static String airportName;
static String city;
static int airportCode;
static int noOfGates;
static int noOfPassengers;
static int noOfAircrafts;
static long helplineNumber;
static int noOfSecurityStaff;

public static boolean createAirportinfo(String aName,String cName,int aCode,int gates,int passengers,int aircrafts,long phone,int security){
boolean isCreated=false;

boolean isAirportName=false;
boolean isCity=false;
boolean isAirportCode=false;
boolean isNoOfGates=false;
boolean isNoOfPassengers=false;
boolean isNoOfAircrafts=false;
boolean isHelplineNumber=false;
boolean isNoOfSecurityStaff=false;

if(aName!=null){
airportName=aName;
isAirportName=true;
}else{
System.out.println("InvalidAirportName");
}

if(cName!=null){
city=cName;
isCity=true;
}else{
System.out.println("InvalidCity");
}

if(aCode>0){
airportCode=aCode;
isAirportCode=true;
}else{
System.out.println("InvalidAirportCode");
}

if(gates>0){
noOfGates=gates;
isNoOfGates=true;
}else{
System.out.println("InvalidNoOfGates");
}

if(passengers>0){
noOfPassengers=passengers;
isNoOfPassengers=true;
}else{
System.out.println("InvalidNoOfPassengers");
}

if(aircrafts>0){
noOfAircrafts=aircrafts;
isNoOfAircrafts=true;
}else{
System.out.println("InvalidNoOfAircrafts");
}

if(phone!=0){
helplineNumber=phone;
isHelplineNumber=true;
}else{
System.out.println("InvalidHelplineNumber");
}

if(security>0){
noOfSecurityStaff=security;
isNoOfSecurityStaff=true;
}else{
System.out.println("InvalidNoOfSecurityStaff");
}

if(isAirportName==true&&isCity==true&&isAirportCode==true&&isNoOfGates==true&&isNoOfPassengers==true&&isNoOfAircrafts==true&&isHelplineNumber==true&&isNoOfSecurityStaff==true){
isCreated=true;
}

return isCreated;
}

public static void getAirportinfo(){
System.out.println("the airportName is"+airportName);
System.out.println("the city is"+city);
System.out.println("the airportCode is"+airportCode);
System.out.println("the noOfGates is"+noOfGates);
System.out.println("the  noOfPassengers is"+noOfPassengers);
System.out.println("the noOfAircrafts is"+noOfAircrafts);
System.out.println("the helplineNumber  is"+helplineNumber);
System.out.println("the noOfSecurityStaff is"+noOfSecurityStaff);
}
}
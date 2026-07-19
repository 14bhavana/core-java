class Temple {

static String templeName;
static String location;
static int templeID;
static int noOfWorkers;
static int noOfVisitors;
static int noOfRooms;
static long contactNumber;
static int rating;


public static boolean createTempleinfo(String name,String loc,int id,int workers,int visitors,int rooms,long phone,int rate){

boolean isCreated=false;

boolean isTempleName=false;
boolean isLocation=false;
boolean isTempleID=false;
boolean isNoOfWorkers=false;
boolean isNoOfVisitors=false;
boolean isNoOfRooms=false;
boolean isContactNumber=false;
boolean isRating=false;


if(name!=null){
templeName=name;
isTempleName=true;
}else{
System.out.println("InvalidTempleName");
}


if(loc!=null){
location=loc;
isLocation=true;
}else{
System.out.println("InvalidLocation");
}


if(id>0){
templeID=id;
isTempleID=true;
}else{
System.out.println("InvalidTempleID");
}


if(workers>0){
noOfWorkers=workers;
isNoOfWorkers=true;
}else{
System.out.println("InvalidNoOfWorkers");
}


if(visitors>0){
noOfVisitors=visitors;
isNoOfVisitors=true;
}else{
System.out.println("InvalidNoOfVisitors");
}


if(rooms>0){
noOfRooms=rooms;
isNoOfRooms=true;
}else{
System.out.println("InvalidNoOfRooms");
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


if(isTempleName==true && isLocation==true && isTempleID==true && isNoOfWorkers==true && isNoOfVisitors==true && isNoOfRooms==true && isContactNumber==true && isRating==true){

isCreated=true;

}


return isCreated;

}



public static void getTempleinfo(){

System.out.println("the templeName is "+templeName);
System.out.println("the location is "+location);
System.out.println("the templeID is "+templeID);
System.out.println("the noOfWorkers is "+noOfWorkers);
System.out.println("the noOfVisitors is "+noOfVisitors);
System.out.println("the noOfRooms is "+noOfRooms);
System.out.println("the contactNumber is "+contactNumber);
System.out.println("the rating is "+rating);

}

}
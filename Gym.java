class Gym {

static String gymName;
static String location;
static int gymID;
static int noOfTrainers;
static int noOfMembers;
static int noOfEquipments;
static long contactNumber;
static int rating;


public static boolean createGyminfo(String name,String loc,int id,int trainers,int members,int equipments,long phone,int rate){

boolean isCreated=false;

boolean isGymName=false;
boolean isLocation=false;
boolean isGymID=false;
boolean isNoOfTrainers=false;
boolean isNoOfMembers=false;
boolean isNoOfEquipments=false;
boolean isContactNumber=false;
boolean isRating=false;


if(name!=null){
gymName=name;
isGymName=true;
}else{
System.out.println("InvalidGymName");
}


if(loc!=null){
location=loc;
isLocation=true;
}else{
System.out.println("InvalidLocation");
}


if(id>0){
gymID=id;
isGymID=true;
}else{
System.out.println("InvalidGymID");
}


if(trainers>0){
noOfTrainers=trainers;
isNoOfTrainers=true;
}else{
System.out.println("InvalidNoOfTrainers");
}


if(members>0){
noOfMembers=members;
isNoOfMembers=true;
}else{
System.out.println("InvalidNoOfMembers");
}


if(equipments>0){
noOfEquipments=equipments;
isNoOfEquipments=true;
}else{
System.out.println("InvalidNoOfEquipments");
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

if(isGymName==true && isLocation==true && isGymID==true && isNoOfTrainers==true && isNoOfMembers==true && isNoOfEquipments==true && isContactNumber==true && isRating==true){

isCreated=true;

}
return isCreated;

}

public static void getGyminfo(){

System.out.println("the gymName is "+gymName);
System.out.println("the location is "+location);
System.out.println("the gymID is "+gymID);
System.out.println("the noOfTrainers is "+noOfTrainers);
System.out.println("the noOfMembers is "+noOfMembers);
System.out.println("the noOfEquipments is "+noOfEquipments);
System.out.println("the contactNumber is "+contactNumber);
System.out.println("the rating is "+rating);

}

}
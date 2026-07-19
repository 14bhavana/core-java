class MobileRecharge {

static String operatorName;
static String location;
static int rechargeID;
static int noOfPlans;
static int noOfCustomers;
static int noOfOffers;
static long contactNumber;
static int rating;


public static boolean createMobileRechargeinfo(String name,String loc,int id,int plans,int customers,int offers,long phone,int rate){

boolean isCreated=false;

boolean isOperatorName=false;
boolean isLocation=false;
boolean isRechargeID=false;
boolean isNoOfPlans=false;
boolean isNoOfCustomers=false;
boolean isNoOfOffers=false;
boolean isContactNumber=false;
boolean isRating=false;


if(name!=null){
operatorName=name;
isOperatorName=true;
}else{
System.out.println("InvalidOperatorName");
}


if(loc!=null){
location=loc;
isLocation=true;
}else{
System.out.println("InvalidLocation");
}


if(id>0){
rechargeID=id;
isRechargeID=true;
}else{
System.out.println("InvalidRechargeID");
}


if(plans>0){
noOfPlans=plans;
isNoOfPlans=true;
}else{
System.out.println("InvalidNoOfPlans");
}


if(customers>0){
noOfCustomers=customers;
isNoOfCustomers=true;
}else{
System.out.println("InvalidNoOfCustomers");
}


if(offers>0){
noOfOffers=offers;
isNoOfOffers=true;
}else{
System.out.println("InvalidNoOfOffers");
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


if(isOperatorName==true && isLocation==true && isRechargeID==true && isNoOfPlans==true && isNoOfCustomers==true && isNoOfOffers==true && isContactNumber==true && isRating==true){

isCreated=true;

}
return isCreated;

}
public static void getMobileRechargeinfo(){

System.out.println("the operatorName is "+operatorName);
System.out.println("the location is "+location);
System.out.println("the rechargeID is "+rechargeID);
System.out.println("the noOfPlans is "+noOfPlans);
System.out.println("the noOfCustomers is "+noOfCustomers);
System.out.println("the noOfOffers is "+noOfOffers);
System.out.println("the contactNumber is "+contactNumber);
System.out.println("the rating is "+rating);

}

}
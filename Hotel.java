class Hotel{
static String hotelName;
static String location;
static int hotelID;
static int noOfStaff;
static int noOfRooms;
static int noOfFloors;
static long contactNumber;
static int rating;

public static boolean createHotelinfo(String hName,String add,int hId,int staff, int rooms,int floors,long phone,int rate){
boolean iscreated=false;
hotelName=hName;
location=add;
hotelID=hId;
noOfStaff=staff;
noOfRooms=rooms;
noOfFloors=floors;
contactNumber=phone;
rating=rate;

iscreated=true;
return iscreated;
}
public  static void getHotelinfo(){
System.out.println("The hotelName is "+hotelName);
System.out.println("The location is "+location);
System.out.println("The hotelID is "+hotelID);
System.out.println("The noOfStaff is "+noOfStaff);
System.out.println("The noOfRooms is "+noOfRooms);
System.out.println("The noOfFloors is "+noOfFloors);
System.out.println("The contactNumber is "+contactNumber);
System.out.println("The rating is "+rating);
}
}
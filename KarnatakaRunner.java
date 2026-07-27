class KarnatakaRunner{
public static void main(String[] args) {
String city = "bangalorePincodes";
String[][] pincodes = Karnataka.getPinCodesByCity(city);
if(pincodes != null) {
for(String[] pincode : pincodes) {
System.out.println("Area : " + pincode[0]);
System.out.println("Pincode : " + pincode[1]);
System.out.println();
}
} else {
            System.out.println("City not found");
}
}}
class SandwichRunner{

public static void main(String args[]){
	System.out.println("main Started");
	
   Sandwich s=new Sandwich(1,"cheese sandwich");
    s.printSandwichdetails();

Sandwich s1=new Sandwich(2,"chocolate Sandwich");
s1.printSandwichdetails();

Sandwich s2=new Sandwich(3,"panner Sandwich");
s2.printSandwichdetails();

Sandwich s3=new Sandwich(4,"veg Sandwich");
s3.printSandwichdetails();


System.out.println("main ended");

}


}
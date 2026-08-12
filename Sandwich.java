class Sandwich{

Sandwich(int id ,String name){
System.out.println("the constrator is invoked");
this.id=id;
this.name=name;
}


int id;
String name;

public void printSandwichdetails(){
System.out.println("the method Started");

System.out.println("the id is "+id);
System.out.println("the name is "+name);
System.out.println("the method ended");

}








}
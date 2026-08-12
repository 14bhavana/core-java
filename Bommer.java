class Bommer {
Bommer(String name,String type,double weight,double length,double speed,
String country,String manufacturer,int range,String material,String missionType){
this.name=name;
this.type=type;
this.weight=weight;
this.length=length;
this.speed=speed;
this.country=country;
this.manufacturer=manufacturer;
this.range=range;
this.material=material;
this.missionType=missionType;
}

String name;
String type;
double weight;
double length;
double speed;
String country;
String manufacturer;
int range;
String material;
String missionType;



public void bommerDetails(){
System.out.println("The Name is "+name);
System.out.println("The Type is "+type);
System.out.println("The Weight is "+weight);
System.out.println("The Length is "+length);
System.out.println("The Speed is "+speed);
System.out.println("The Country is "+country);
System.out.println("The Manufacturer is "+manufacturer);
System.out.println("The Range is "+range);
System.out.println("The Material is "+material);
System.out.println("The MissionType is "+missionType);
}
}

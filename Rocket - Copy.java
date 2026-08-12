class Rocket {

Rocket(String name,String fuelType,double height,double weight,double thrust,int stages,
String country,String manufacturer,double payloadCapacity,String missionType){
this.name=name;
this.fuelType=fuelType;
this.height=height;
this.weight=weight;
this.thrust=thrust;
this.stages=stages;
this.country=country;
this.manufacturer=manufacturer;
this.payloadCapacity=payloadCapacity;
this.missionType=missionType;
}

String name;
String fuelType;
double height;
double weight;
double thrust;
int stages;
String country;
String manufacturer;
double payloadCapacity;
String missionType;


public void rocketDetails(){
System.out.println("Name: "+name);
System.out.println("FuelType: "+fuelType);
System.out.println("Height: "+height);
System.out.println("Weight: "+weight);
System.out.println("Thrust: "+thrust);
System.out.println("Stages: "+stages);
System.out.println("Country: "+country);
System.out.println("Manufacturer: "+manufacturer);
System.out.println("PayloadCapacity: "+payloadCapacity);
System.out.println("MissionType: "+missionType);
}
}

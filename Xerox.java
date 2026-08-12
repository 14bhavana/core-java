class Xerox {
Xerox(String name,String model,String color,double weight,double height,double width,
String type,String manufacturer,int speed,String paperCapacity){
this.name=name;
this.model=model;
this.color=color;
this.weight=weight;
this.height=height;
this.width=width;
this.type=type;
this.manufacturer=manufacturer;
this.speed=speed;
this.paperCapacity=paperCapacity;
}

String name;
String model;
String color;
double weight;
double height;
double width;
String type;
String manufacturer;
int speed;
String paperCapacity;


public void xeroxDetails(){
System.out.println("The Name is "+name);
System.out.println("The Model is "+model);
System.out.println("The Color is "+color);
System.out.println("The Weight is "+weight);
System.out.println("The Height is "+height);
System.out.println("The Width is "+width);
System.out.println("The Type is "+type);
System.out.println("The Manufacturer is "+manufacturer);
System.out.println("The Speed is "+speed);
System.out.println("The PaperCapacity is "+paperCapacity);
}
}

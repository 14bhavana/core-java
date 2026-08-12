class Umbrella {

Umbrella(String name,String brand,String color,double price,double length,double weight,
String material,String type,String manufacturer,String usage){
this.name=name;
this.brand=brand;
this.color=color;
this.price=price;
this.length=length;
this.weight=weight;
this.material=material;
this.type=type;
this.manufacturer=manufacturer;
this.usage=usage;
}

String name;
String brand;
String color;
double price;
double length;
double weight;
String material;
String type;
String manufacturer;
String usage;


public void umbrellaDetails(){
System.out.println("The Name is "+name);
System.out.println("The Brand is "+brand);
System.out.println("The Color is "+color);
System.out.println("The Price is "+price);
System.out.println("The Length is "+length);
System.out.println("The Weight is "+weight);
System.out.println("The Material is "+material);
System.out.println("The Type is "+type);
System.out.println("The Manufacturer is "+manufacturer);
System.out.println("The Usage is "+usage);
}
}

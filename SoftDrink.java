class SoftDrink {

SoftDrink(String name,String brand,String flavor,double volume,double price,
String color,String type,String manufacturer,int calories,String packaging){
this.name=name;
this.brand=brand;
this.flavor=flavor;
this.volume=volume;
this.price=price;
this.color=color;
this.type=type;
this.manufacturer=manufacturer;
this.calories=calories;
this.packaging=packaging;
}
String name;
String brand;
String flavor;
double volume;
double price;
String color;
String type;
String manufacturer;
int calories;
String packaging;



public void softDrinkDetails(){
System.out.println("The Name is "+name);
System.out.println("The Brand is "+brand);
System.out.println("The Flavor is "+flavor);
System.out.println("The Volume is "+volume);
System.out.println("The Price is "+price);
System.out.println("The Color is "+color);
System.out.println("The Type is "+type);
System.out.println("The Manufacturer is "+manufacturer);
System.out.println("The Calories are "+calories);
System.out.println("The Packaging is "+packaging);
}
}

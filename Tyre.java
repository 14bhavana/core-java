class Tyre {

Tyre(String name,String brand,String type,double diameter,double width,double price,
String material,String color,int warrantyYears,String usage){
this.name=name;
this.brand=brand;
this.type=type;
this.diameter=diameter;
this.width=width;
this.price=price;
this.material=material;
this.color=color;
this.warrantyYears=warrantyYears;
this.usage=usage;
}
String name;
String brand;
String type;
double diameter;
double width;
double price;
String material;
String color;
int warrantyYears;
String usage;



public void tyreDetails(){
System.out.println("The Name is "+name);
System.out.println("The Brand is "+brand);
System.out.println("The Type is "+type);
System.out.println("The Diameter is "+diameter);
System.out.println("The Width is "+width);
System.out.println("The Price is "+price);
System.out.println("The Material is "+material);
System.out.println("The Color is "+color);
System.out.println("The WarrantyYears are "+warrantyYears);
System.out.println("The Usage is "+usage);
}
}

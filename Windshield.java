class Windshield {
Windshield(String name,String brand,String type,double height,double width,double thickness,
String material,String color,int warrantyYears,String usage){
this.name=name;
this.brand=brand;
this.type=type;
this.height=height;
this.width=width;
this.thickness=thickness;
this.material=material;
this.color=color;
this.warrantyYears=warrantyYears;
this.usage=usage;
}

String name;
String brand;
String type;
double height;
double width;
double thickness;
String material;
String color;
int warrantyYears;
String usage;



public void windshieldDetails(){
System.out.println("The Name is "+name);
System.out.println("The Brand is "+brand);
System.out.println("The Type is "+type);
System.out.println("The Height is "+height);
System.out.println("The Width is "+width);
System.out.println("The Thickness is "+thickness);
System.out.println("The Material is "+material);
System.out.println("The Color is "+color);
System.out.println("The WarrantyYears are "+warrantyYears);
System.out.println("The Usage is "+usage);
}
}

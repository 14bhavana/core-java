class ArtMaterial {

ArtMaterial(String name,String brand,String type,String color,double price,double weight,
String material,String usage,String originCountry,String packaging){
this.name=name;
this.brand=brand;
this.type=type;
this.color=color;
this.price=price;
this.weight=weight;
this.material=material;
this.usage=usage;
this.originCountry=originCountry;
this.packaging=packaging;
}

String name;
String brand;
String type;
String color;
double price;
double weight;
String material;
String usage;
String originCountry;
String packaging;



public void artMaterialDetails(){
System.out.println("The Name is "+name);
System.out.println("The Brand is "+brand);
System.out.println("The Type is "+type);
System.out.println("The Color is "+color);
System.out.println("The Price is "+price);
System.out.println("The Weight is "+weight);
System.out.println("The Material is "+material);
System.out.println("The Usage is "+usage);
System.out.println("The OriginCountry is "+originCountry);
System.out.println("The Packaging is "+packaging);
}
}

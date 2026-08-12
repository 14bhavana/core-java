class Stamp {
Stamp(String name,String country,String year,String color,double value,
String material,String shape,String theme,String designer,String usage){
this.name=name;
this.country=country;
this.year=year;
this.color=color;
this.value=value;
this.material=material;
this.shape=shape;
this.theme=theme;
this.designer=designer;
this.usage=usage;
}

String name;
String country;
String year;
String color;
double value;
String material;
String shape;
String theme;
String designer;
String usage;



public void stampDetails(){
System.out.println("The Name is "+name);
System.out.println("The Country is "+country);
System.out.println("The Year is "+year);
System.out.println("The Color is "+color);
System.out.println("The Value is "+value);
System.out.println("The Material is "+material);
System.out.println("The Shape is "+shape);
System.out.println("The Theme is "+theme);
System.out.println("The Designer is "+designer);
System.out.println("The Usage is "+usage);
}
}

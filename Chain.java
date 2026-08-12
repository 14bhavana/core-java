class Chain{
Chain(String material,String color,double length,double weight,String chainType,String design,String claspType,double thickness,String stoneType,
String finish){
this.material=material;
this.color=color;
this.length=length;
this.weight=weight;
this.chainType=chainType;
this.design=design;
this.claspType=claspType;
this.thickness=thickness;
this.stoneType=stoneType;
this.finish=finish;



}
String material;
String color;
double length;
double weight;
String chainType;
String design;
String claspType;
double thickness;
String stoneType;
String finish;


public void chainDetails(){
System.out.println("The material is "+material);
System.out.println("The color is "+color);
System.out.println("The lengthis "+length);
System.out.println("The weight is "+weight);
System.out.println("The chainType is "+chainType);
System.out.println("The design is "+design);
System.out.println("The claspType is "+claspType);
System.out.println("The thickness is "+thickness);
System.out.println("The stoneType is "+stoneType);
System.out.println("The finish is "+finish);




}

}
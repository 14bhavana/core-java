class Specs{
Specs(String material,String color, double size, double weight, String shape, String design, String closureType, 
double chainLength, String stoneType, String finish){
this.material= material;
this.color=color;
this.size= size;
this.weight=weight;
this.shape=shape;
this.design=design;
this.closureType=closureType;
this.chainLength=chainLength;
this.stoneType=stoneType;
this.finish=finish;


}
String material;
String color;
double size;
double weight;
String shape;
String design;
String closureType;
double chainLength;
String stoneType;
String finish;

public void  specsDetails(){
System.out.println("the material is "+material);
System.out.println("the color is "+color);
System.out.println("the weight is "+weight);
System.out.println("the shape is "+shape);
System.out.println("the design is "+design);
System.out.println("the closureType is "+closureType);
System.out.println("the chainLength is "+chainLength);
System.out.println("the stoneType is "+stoneType);
System.out.println("the finish is "+finish);

}






}
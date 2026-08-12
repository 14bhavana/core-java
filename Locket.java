class Locket{
Locket(String locketName,  String locketType,  String locketColor,  String locketMaterial, String locketSize, 
int locketPrice, int locketWeight, String locketDesign, String locketImage, String locketQuantity
){
this.locketName= locketName;
this.locketType=locketType;
this.locketColor=locketColor;
this.locketMaterial=locketMaterial;
this.locketSize=locketSize;
this.locketPrice=locketPrice;
this.locketWeight=locketWeight;
this.locketDesign=locketDesign;
this.locketImage=locketImage;
this.locketQuantity=locketQuantity;
}
String locketName;
String locketType;
String locketColor;
String locketMaterial;
String locketSize;
int locketPrice;
int locketWeight;
String locketDesign;
String locketImage;
String locketQuantity;


public void locketDetails(){
	
	
System.out.println("The locketname is "+locketName);
System.out.println("The lockettype is "+locketType);
System.out.println("The locketcolor is "+locketColor);
System.out.println("The locketmaterial is "+locketMaterial);
System.out.println("The locketsize is "+locketSize);
System.out.println("The locketprice is "+locketPrice);
System.out.println("The locketWeight is "+locketWeight);
System.out.println("The locketdesign is "+locketDesign);
System.out.println("The locketimage is "+locketImage);
System.out.println("The locketquantity is "+locketQuantity);

}

}
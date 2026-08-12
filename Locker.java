class Locker {
Locker(String material, String color, double height, double width, double depth,
           String lockerType, String lockType, int numberOfShelves, String design, String finish) {
this.material = material;
this.color = color;
this.height = height;
this.width = width;
this.depth = depth;
this.lockerType = lockerType;
this.lockType = lockType;
this.numberOfShelves = numberOfShelves;
this.design = design;
this.finish = finish;
    }

String material;
String color;
    double height;
    double width;
    double depth;
    String lockerType;
    String lockType;
    int numberOfShelves;
    String design;
    String finish;

 
    
    
public void lockerDetails() {
System.out.println("The material is " + material);
System.out.println("The color is " + color);
System.out.println("The height is " + height);
System.out.println("The width is " + width);
System.out.println("The depth is " + depth);
System.out.println("The lockerType is " + lockerType);
System.out.println("The lockType is " + lockType);
System.out.println("The numberOfShelves is " + numberOfShelves);
System.out.println("The design is " + design);
System.out.println("The finish is " + finish);
    }
}

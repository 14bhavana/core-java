class WindshieldRunner {
public static void main(String[] args){

Windshield w1=new Windshield("FrontShield","SaintGobain","Laminated",120.0,150.0,0.5,"Glass","Clear",5,"Car");
w1.windshieldDetails();

Windshield w2=new Windshield("RearShield","AsahiGlass","Tempered",110.0,140.0,0.4,"Glass","Tinted",4,"SUV");
w2.windshieldDetails();


Windshield w3=new Windshield("SideShield","Pilkington","Laminated",100.0,130.0,0.35,"Glass","Green",3,"Truck");
w3.windshieldDetails();
}
}

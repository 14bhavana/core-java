class XeroxRunner {
public static void main(String[] args){

Xerox x1=new Xerox("XeroxWorkCentre","WC3025","White",11.4,14.3,15.8,"Laser","Xerox",21,"150Sheets");
x1.xeroxDetails();

Xerox x2=new Xerox("XeroxVersaLink","VL7020","Gray",25.0,20.0,18.0,"Inkjet","Xerox",30,"250Sheets");
x2.xeroxDetails();

Xerox x3=new Xerox("XeroxPhaser","P6510","Black",18.5,16.0,17.0,"Laser","Xerox",28,"200Sheets");
x3.xeroxDetails();
}
}

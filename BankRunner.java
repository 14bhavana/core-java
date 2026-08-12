class  BankRunner{
public static void main(String [] args){
 
 String axisbankbranches[]={"kengri","rajajinagar","vijaynagar","btm"};
 String axisifsccodes[]={"UTIB0003126","UTIB0000559","UTIB0000468","UTIB0001615"};

Bank bank=new Bank();
bank.bankId=1;
bank.branches=axisbankbranches;
bank.ifsccodes=axisifsccodes;
bank.location="banglore";
bank.address="No. 140, 1st Main Road, Kengeri Satellite Town, Bangalore – 560060";
 for(String axisbankbranche:bank.branches){
 System.out.println("the barnches of banks are"+axisbankbranche);
 
 }
 for(String axisifsccode:bank.ifsccodes){
	 System.out.println("the ifsccode of banks are"+ifsccodes); 
 }
 String sbibankbranches[]={"btm","rajinagar","kengri","vijaynagar"};
  String sbiifsccodes[]={"SBIN0021377","SBIN0040197","SBIN0011282","SBIN0040197"};
 Bank bank1=new Bank();
 bank1.bankId=2;
 bank1.branches=sbibankbranches;
 bank1.ifsccodes=sbiifsccodes;
 bank1.location="banglore";
 bank1.address="Vijayanagar, Bangalore – 560040";
 
 for(String sbibankbranche:bank1.branches){
 System.out.println("the barnches of banks are"+sbibankbranche);
 
 }
 for(String sbiifsccode:bank1.ifsccodes){
	 System.out.println("the ifsccode of banks are"+ifsccode); 
 }
 String canarabankbranches[]={"btm","rajinagar","kengri","vijaynagar"};
  String canaraifsccodes[]={"CNRB0002433","CNRB0010408","CNRB0010462","CNRB0001146"};
 Bank bank2=new  Bank();
 bank2.bankId=3;
 bank2.branches=canarabankbranches;
 bank2.ifsccodes=canaraifsccodes;
 bank2.location=banglore;
 bank2.address="57–58, BTM 1st Stage, 2nd, 100 Ft Road, B.G. Circle, Bangalore – 560079";
 
 for(String canarabankbranche:bank2.branches){
 System.out.println("the barnches of banks are"+canarabankbranche);
 
 }
 for(String canaraifsccode:bank2.ifsccodes){
	 System.out.println("the ifsccode of banks are"+ifsccode); 
 }
}
}
public class  BankAccount {
int accounNamber;
String owner;
double blance;
BankAccount(){
  accounNamber=0;
  owner="unknow";
  blance=0;  
}
BankAccount(int newAccounNamber){
    accounNamber=newAccounNamber;
    owner=":unknow";
    blance=0;  
}
BankAccount(int newAccounNamber,String newOwner,double newBlance){
    accounNamber=newAccounNamber;
 owner=newOwner;
 blance=newBlance;
}
  void deposit(double amount){
    blance=blance+amount;
}
void withdraw(double amount){
    if(amount<=blance){
     blance=blance-amount;   
    }else{
        System.out.println("insufficient blance!");
    }
}
void displayInfo(){
    System.out.println("Account Namber"+accounNamber);
    System.out.println("owenre"+owner);
    System.out.println("Blance"+blance);
}
public static void main (String[] args){
   BankAccount p1=new BankAccount();
    BankAccount p2=new BankAccount(1604);
    BankAccount p3=new BankAccount(1604,"eden",100);
   p3.deposit(200);
   p3.withdraw(200);
   p1. displayInfo();
   p3. displayInfo();
   p2. displayInfo();
}}
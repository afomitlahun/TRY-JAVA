public class Conover {
  String name;
  int price;
  Conover(){
    name="unmnow";
    price=0;
  }
 Conover(String newName,int newprice){
 name=newName;
 price=newprice;
 }
 void disply(){
    System.out. println("name:"+name);
     System.out .println("price:"+price);
 }
 public static void main (String[] args){
   Conover p1=new Conover();
   Conover p2=new Conover("hi",500);
   Conover p3=new Conover("bn",600);
   p1.disply();
   p2.disply();
   p3.disply();
 }

}
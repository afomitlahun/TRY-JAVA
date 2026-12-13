public class Static{
    double radius;
    static int numberInc=0;
    Static( ) {
     radius=0;
     numberInc++ ;    
    }
 Static(double newradius ) {
     radius=newradius; 
     numberInc++ ; 
    }
    static int getNumber(){
        return numberInc++ ;
    }
    double getArea(int num,int num){
        return  radius* radius;
    }
 public static void main (String[] args){
     Static nu = new Static(5,5);
     nu.getNumber();
     nu.getArea();
   }

}
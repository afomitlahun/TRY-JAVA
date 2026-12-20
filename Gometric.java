import java.util.Date;
 public class Gometric {
    private String color="white";
    private boolean filled;
    private Date dateCreated=new Date();

    public Gometric() {
  
    }
    public Gometric(String color,boolean filled){
            this.color=color;
            this.filled=filled;
    }
    public String getColor (){
        return color;
    }
   public void setColor(String color){
this.color=color;
   } 
   public boolean isFilled()  {
    return filled;
   }
   public void  setFilled(boolean filled){
    this.filled=filled;
   }
   public Date getDateCreated(){
    return dateCreated;
   }
   /*return Gometric vallue*/
   public String toString(){
    return "creted on "+dateCreated+"color"+color+"and filled"+filled;
   }
}
   class Circle extends Gometric{
    private double ridus;
   
 public  Circle(){

 }
    public  Circle(double ridus){
      this.ridus=ridus;
   }
    public  Circle(double ridus,boolean filled,String color){
        this.ridus=ridus;
        setColor(color);
        setFilled(filled);
    }
    public double getRidus(){
        return ridus;
    }
    public void setRidus(double ridus){
         this.ridus=ridus;
    }
    public double getDimeter(){
        return 2*ridus;
    }
    public double getArea(){
        return Math.PI*2*ridus;
    }
   }
   class Rectangle extends  Gometric {
    private double width;
    private double height;

    public Rectangle(){

    }

    public Rectangle(double width, double height,String color,boolean filled){
     this.width=width;
     this.height=height;
     setColor(color);
     setFilled(filled);
    }
    public double getWidth(){
     return width;   
    }
    public void setWidth(double width){
        this.width=width;
    }
    public double getHeight(){
        return height;
    }
    public void setHeight(double height ){
        this.height=height;
    }
    public double getArea(){
        return width*heigth;
    }
    
   }
    class test{
    public static void main(String[] args){
        Circle circle = new circle(1);
         System.out.println("a circle"+toString());
        System.out.println("Circle Area"+getArea());
        System.out.println("radus"+getRidus());


        Rectangle rectangle= new  Rectangle(2,4);
        System.out.println("a rectangle"+toString());
        System.out .println("rectangle=  width"+getWidth()+"height"+getHeight());
         System.out.println("area opf rectangle"+getArea());
    }
   }

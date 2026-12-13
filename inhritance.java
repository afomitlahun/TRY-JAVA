import java.util.Date;
public class Gometric{
   private String color;
   private Date dateCreated;

   public Gometric(){
   this.dateCreated = new Date();
   }
   public  Gometric(String color){
      this();// yhe yeleygnawen parametr yrlrlewn yeterawal
      this.color = color;//this sanaderg kaderegnew mawezageb new computerun this.color yenegeru fild color wede constracter  yegebaw  parameter
      // lemsale yeteleyaya kehon gn smu   public  Gometric(String newcolor){
      //                                    color= newcolor;
   }
   public String getColor(){//get privet filed wagan we wchi return yadergal
      return color;
   }
   public Date getDateCreated(){
      return dateCreated;
   }
   public void setColor(String color){// filed wagan ykeyral mnm aymelsmslezi void hone  deatecreated lay sett yelem b.c kenu aykeyerm

   }
    public void displayInfo(){  // void slalew programu yann waga melso metekem aychilum  e.x string c = o.displayInfo(); yhe shtet new 
    \\ zm blo gn syatem .out slalew screen lay ytayal
      System.out.println("color="+color+"created on" +dateCreated)
   }
   class Circle extends Gometric{
      private int radius;
   }
   public Circle(){  // ahun snayew eko bado new gn  kparentn Gometric() yehen bado constractern teral 

   }

      public Circle(String color,int radius){
         super(color);
         this.radius = ;
   }
   public int getRadius(){// radius ymelsal(return)
      return radius;
   }
   public  void setRadius(int radius){
      this.radius=radius;
   }
   public double getArea(){
      return Math.PI*radius*radius;
   }
   public double getCirumference(){
      return 2*Math.PI*radius;
   }
   public double getDiameter(){
      return 2*radius;
   }
   @Override 
   public void displayInfo(){
      super.displayInfo();
      System.out.println("Radius"+radius)
   }
   class Rectangle extend Gometric{
    private int width;
    private int height;
   }
   public Rectangle(){ 

   }
   public Rectangle (string color,int width,int height){
      super(color);
      this.width=width;
      this.height=height;
   }
   public int getWidth(){
      return width;
   }
   public setWidth(int width ){
    this.width=width;
   }
   public int getHeight(){
      return height;
   }
   public setHeight(int height ){
    this.height=height;
   }
   public double getArea(){
      return height*width;
   }
   public double getPerimeter(){
      return 2*(height+width);
   }
@Override
public void displayInfo(){
   super.displayInfo();
   System.out.println("width"+width+"height"+height);
}
public class Test {
   public static void main(String[] args){
      //Gometrcic object
      Gometric o=new Gometric("blue")
      o.displayInfo();
      o.setColor("Brown");
      o.displayInfo();

      // 2. Cirle
      Circle c1=new Circle("Green,2");
      System.out.println("Radius of c1="+c1.getRadius());
      System.out.println("Area of c1="+c1.getArea());
      System.out.println("Circumfrince of c1="+c1.getCirumference());
      System.out.println("Dimeter of c1="+c1.getDiameter());
      c1.displayInfo();


      //3.rectangle
       Rectangle r1 = new Rectangle("yellow",5,6);
       System.out.println("width of r1="+r1.getWidth());
      System.out.println("Area of r1="+r1.getArea());
      System.out.println("Circumfrince of r1="+r1.getHeight());
      System.out.println("Dimeter of r1="+r1.getPerimeter());
      r1.displayInfo();


   }
}
} 
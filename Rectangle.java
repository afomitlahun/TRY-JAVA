public class Rectangle{
    double width;
    double height;

    Rectangle(){
       width=1;
      height=1; 
    }

    Rectangle(double newWidth,double newHeight){
       width=newWidth;
      height=newHeight; 
    }
    double getArea(){
        return width*height;
    }
     double getPrametr(){
        return (width+height)*2;
    }
    void disply(){
        System.out.println("width:"+width);
        System.out.println("hight:"+height);
        System.out.println("Area:"+getArea());
        System.out.println("getPrametr:"+getPrametr());

    }
public static void main(String[]args){
 Rectangle p1=new Rectangle ();
 Rectangle p2=new Rectangle (3,4);
 p1.disply();
 p2.disply();tttt
}
}
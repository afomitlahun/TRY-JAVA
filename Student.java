public class Student {
    String name;
    int age;
   Student(String newName,int newAge){
    name = newName;
    age = newAge; 
   }
void displayInfo() {
    System.out.println("name:"+name);
    System.out.println("Age:"+age); 
}
public static void main(String[]args){
    Student c1=new Student ("eden",21);
    c1.displayInfo();
}

}